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
 *  com.megacrit.cardcrawl.characters.Ironclad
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
import com.megacrit.cardcrawl.characters.Ironclad;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.screens.charSelect.CharacterOption;
import com.megacrit.cardcrawl.screens.charSelect.CharacterSelectScreen;
import feminization.charSelect.CharacterChangePart;
import feminization.utils.CharacterSelectionInfo;
import feminization.utils.FeminizationUtil;
import java.lang.reflect.Method;

public class IroncladChangePatch {
    public static CharacterChangePart ironcladPart = new CharacterChangePart(
        FeminizationUtil.ironcladSelections,
        "images/ui/charSelect/ironcladPortrait.jpg",
        false,
        () -> FeminizationUtil.ironcladSelected,
        (v) -> { FeminizationUtil.ironcladSelected = v; }
    );

    @SpirePatch(clz=CharacterSelectScreen.class, method="update")
    public static class update {
        @SpirePostfixPatch
        public static void postfix(CharacterSelectScreen characterSelectScreen) {
            if (CardCrawlGame.chosenCharacter == AbstractPlayer.PlayerClass.IRONCLAD) {
                for (CharacterOption characterOption : characterSelectScreen.options) {
                    if (characterOption.c.chosenClass != CardCrawlGame.chosenCharacter) continue;
                    if (characterOption.selected) {
                        ironcladPart.update(characterOption);
                    } else {
                        ironcladPart.disable();
                    }
                    break;
                }
            } else {
                ironcladPart.disable();
            }
        }
    }

    @SpirePatch(clz=CharacterSelectScreen.class, method="render")
    public static class render {
        @SpirePostfixPatch
        public static void postfix(CharacterSelectScreen characterSelectScreen, SpriteBatch spriteBatch) {
            if (CardCrawlGame.chosenCharacter == AbstractPlayer.PlayerClass.IRONCLAD) {
                for (CharacterOption characterOption : characterSelectScreen.options) {
                    if (characterOption.c.chosenClass != CardCrawlGame.chosenCharacter) continue;
                    if (!characterOption.selected) break;
                    ironcladPart.render(spriteBatch);
                    break;
                }
            }
        }
    }

    @SpirePatch(clz=Ironclad.class, method="<ctor>")
    public static class changeAnim {
        @SpirePostfixPatch
        public static void postfix(Ironclad ironclad, String string) throws Exception {
            if (FeminizationUtil.ironcladSelections.size() < 1) {
                return;
            }
            CharacterSelectionInfo characterSelectionInfo = FeminizationUtil.ironcladSelections.get(FeminizationUtil.ironcladSelected);
            FeminizationUtil.ironcladId = characterSelectionInfo.id;
            if (characterSelectionInfo.shoulderImg != null) {
                ironclad.shoulderImg = ImageMaster.loadImage((String)characterSelectionInfo.shoulderImg);
            }
            if (characterSelectionInfo.shoulder2Img != null) {
                ironclad.shoulder2Img = ImageMaster.loadImage((String)characterSelectionInfo.shoulder2Img);
            }
            if (characterSelectionInfo.corpseImg != null) {
                ironclad.corpseImg = ImageMaster.loadImage((String)characterSelectionInfo.corpseImg);
            }
            AnimationStateData animationStateData = null;
            if (characterSelectionInfo.atlas != null && characterSelectionInfo.json != null) {
                Method method = SuperclassFinder.getSuperClassMethod(ironclad.getClass(), (String)"loadAnimation", (Class[])new Class[]{String.class, String.class, Float.TYPE});
                method.setAccessible(true);
                method.invoke(ironclad, characterSelectionInfo.atlas, characterSelectionInfo.json, Float.valueOf(1.0f));
                AnimationState.TrackEntry trackEntry = ironclad.state.setAnimation(0, "Idle", true);
                animationStateData = FeminizationUtil.getField(ironclad, "stateData");
                animationStateData.setMix("Hit", "Idle", 0.1f);
                trackEntry.setTimeScale(0.6f);
            }
            if (characterSelectionInfo.customAnim != null) {
                characterSelectionInfo.customAnim.character = ironclad;
                characterSelectionInfo.customAnim.stateData = animationStateData;
                characterSelectionInfo.customAnim.run();
            }
        }
    }
}

