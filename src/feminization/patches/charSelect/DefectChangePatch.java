/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  basemod.helpers.SuperclassFinder
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.esotericsoftware.spine.AnimationState$TrackEntry
 *  com.esotericsoftware.spine.AnimationStateData
 *  com.evacipated.cardcrawl.modthespire.lib.SpirePatch
 *  com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch
 *  com.megacrit.cardcrawl.characters.AbstractPlayer$PlayerClass
 *  com.megacrit.cardcrawl.characters.Defect
 *  com.megacrit.cardcrawl.core.CardCrawlGame
 *  com.megacrit.cardcrawl.helpers.ImageMaster
 *  com.megacrit.cardcrawl.screens.charSelect.CharacterOption
 *  com.megacrit.cardcrawl.screens.charSelect.CharacterSelectScreen
 */
package feminization.patches.charSelect;

import basemod.helpers.SuperclassFinder;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.esotericsoftware.spine.AnimationState;
import com.esotericsoftware.spine.AnimationStateData;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.characters.Defect;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.screens.charSelect.CharacterOption;
import com.megacrit.cardcrawl.screens.charSelect.CharacterSelectScreen;
import feminization.charSelect.CharacterChangePart;
import feminization.utils.CharacterSelectionInfo;
import feminization.utils.FeminizationUtil;
import java.lang.reflect.Method;

public class DefectChangePatch {
    public static CharacterChangePart defectPart = new CharacterChangePart(
        FeminizationUtil.defectSelections,
        "images/ui/charSelect/defectPortrait.jpg",
        false,
        () -> FeminizationUtil.defectSelected,
        (v) -> { FeminizationUtil.defectSelected = v; }
    );

    @SpirePatch(clz=CharacterSelectScreen.class, method="update")
    public static class update {
        @SpirePostfixPatch
        public static void postfix(CharacterSelectScreen characterSelectScreen) {
            if (CardCrawlGame.chosenCharacter == AbstractPlayer.PlayerClass.DEFECT) {
                for (CharacterOption characterOption : characterSelectScreen.options) {
                    if (characterOption.c.chosenClass != CardCrawlGame.chosenCharacter) continue;
                    if (characterOption.selected) {
                        defectPart.update(characterOption);
                    } else {
                        defectPart.disable();
                    }
                    break;
                }
            } else {
                defectPart.disable();
            }
        }
    }

    @SpirePatch(clz=CharacterSelectScreen.class, method="render")
    public static class render {
        @SpirePostfixPatch
        public static void postfix(CharacterSelectScreen characterSelectScreen, SpriteBatch spriteBatch) {
            if (CardCrawlGame.chosenCharacter == AbstractPlayer.PlayerClass.DEFECT) {
                for (CharacterOption characterOption : characterSelectScreen.options) {
                    if (characterOption.c.chosenClass != CardCrawlGame.chosenCharacter) continue;
                    if (!characterOption.selected) break;
                    defectPart.render(spriteBatch);
                    break;
                }
            }
        }
    }

    @SpirePatch(clz=Defect.class, method="<ctor>")
    public static class changeAnim {
        @SpirePostfixPatch
        public static void postfix(Defect defect, String string) throws Exception {
            if (FeminizationUtil.defectSelections.size() < 1) {
                return;
            }
            CharacterSelectionInfo characterSelectionInfo = FeminizationUtil.defectSelections.get(FeminizationUtil.defectSelected);
            if (characterSelectionInfo.shoulderImg != null) {
                defect.shoulderImg = ImageMaster.loadImage((String)characterSelectionInfo.shoulderImg);
            }
            if (characterSelectionInfo.shoulder2Img != null) {
                defect.shoulder2Img = ImageMaster.loadImage((String)characterSelectionInfo.shoulder2Img);
            }
            if (characterSelectionInfo.corpseImg != null) {
                defect.corpseImg = ImageMaster.loadImage((String)characterSelectionInfo.corpseImg);
            }
            if (characterSelectionInfo.atlas != null && characterSelectionInfo.json != null) {
                Method method = SuperclassFinder.getSuperClassMethod(defect.getClass(), (String)"loadAnimation", (Class[])new Class[]{String.class, String.class, Float.TYPE});
                method.setAccessible(true);
                method.invoke(defect, characterSelectionInfo.atlas, characterSelectionInfo.json, Float.valueOf(1.0f));
                AnimationState.TrackEntry trackEntry = defect.state.setAnimation(0, "Idle", true);
                AnimationStateData animationStateData = FeminizationUtil.getField(defect, "stateData");
                animationStateData.setMix("Hit", "Idle", 0.1f);
                trackEntry.setTimeScale(0.6f);
            }
        }
    }
}

