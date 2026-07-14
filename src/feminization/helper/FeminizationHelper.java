/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  basemod.BaseMod
 *  basemod.helpers.SuperclassFinder
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.g2d.TextureAtlas
 *  com.esotericsoftware.spine.AnimationState
 *  com.esotericsoftware.spine.AnimationStateData
 *  com.esotericsoftware.spine.Skeleton
 *  com.esotericsoftware.spine.SkeletonData
 *  com.esotericsoftware.spine.SkeletonJson
 *  com.megacrit.cardcrawl.characters.TheSilent
 *  com.megacrit.cardcrawl.characters.Watcher
 *  com.megacrit.cardcrawl.core.CardCrawlGame
 *  com.megacrit.cardcrawl.core.Settings
 *  com.megacrit.cardcrawl.core.Settings$GameLanguage
 *  com.megacrit.cardcrawl.helpers.ImageMaster
 *  com.megacrit.cardcrawl.localization.UIStrings
 */
package feminization.helper;

import basemod.BaseMod;
import basemod.helpers.SuperclassFinder;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.esotericsoftware.spine.AnimationState;
import com.esotericsoftware.spine.AnimationStateData;
import com.esotericsoftware.spine.Skeleton;
import com.esotericsoftware.spine.SkeletonData;
import com.esotericsoftware.spine.SkeletonJson;
import com.megacrit.cardcrawl.characters.TheSilent;
import com.megacrit.cardcrawl.characters.Watcher;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.localization.UIStrings;
import feminization.FeminizationMod;
import feminization.utils.CharacterSelectionInfo;
import feminization.utils.FeminizationUtil;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;

public class FeminizationHelper {
    public static void addStrings() {
        if (Settings.language == Settings.GameLanguage.ZHS || Settings.language == Settings.GameLanguage.ZHT) {
            String string = Gdx.files.internal("feminizationResources/localization/zhs/ui.json").readString(String.valueOf(StandardCharsets.UTF_8));
            BaseMod.loadCustomStrings(UIStrings.class, (String)string);
        } else {
            String string = Gdx.files.internal("feminizationResources/localization/eng/ui.json").readString(String.valueOf(StandardCharsets.UTF_8));
            BaseMod.loadCustomStrings(UIStrings.class, (String)string);
        }
    }

    public static void addCharacterSkins() {
        UIStrings uIStrings = CardCrawlGame.languagePack.getUIString("CharacterSkin_Feminization");
        String[] stringArray = uIStrings.TEXT;
        FeminizationUtil.ironcladSelections.add(0, new CharacterSelectionInfo.Builder().name(stringArray[0]).create());
        FeminizationUtil.ironcladSelections.add(1, new CharacterSelectionInfo.Builder().name(stringArray[1]).bgCharImg("feminizationResources/images/ui/charSelect/ironcladPortrait-2.jpg").shoulderImg("feminizationResources/images/characters/ironclad-2/shoulder.png").shoulder2Img("feminizationResources/images/characters/ironclad-2/shoulder2.png").corpseImg("feminizationResources/images/characters/ironclad-2/corpse.png").atlas("feminizationResources/images/characters/ironclad-2/idle/skeleton.atlas").json("feminizationResources/images/characters/ironclad-2/idle/skeleton.json").canHalfHealth(true).create());
        FeminizationUtil.silentSelections.add(0, new CharacterSelectionInfo.Builder().name(stringArray[0]).create());
        FeminizationUtil.silentSelections.add(1, new CharacterSelectionInfo.Builder().name(stringArray[2]).bgCharImg("feminizationResources/images/ui/charSelect/silentPortrait.png").bgCharImgNsfw("feminizationResources/images/ui/charSelect/silentPortrait2.png").atlas("feminizationResources/images/characters/theSilent-2/idle/hunter2.atlas").json("feminizationResources/images/characters/theSilent-2/idle/hunter2.json").customAnim(new CharacterSelectionInfo.CharacterRunnable(){

            @Override
            public void run() {
                if (!(this.character instanceof TheSilent)) {
                    return;
                }
                TheSilent theSilent = (TheSilent)this.character;
                theSilent.corpseImg = FeminizationMod.activeH ? ImageMaster.loadImage((String)"feminizationResources/images/characters/theSilent-2/corpse_nsfw.png") : ImageMaster.loadImage((String)"feminizationResources/images/characters/theSilent-2/corpse.png");
            }
        }).canHalfHealth(true).create());
        FeminizationUtil.defectSelections.add(0, new CharacterSelectionInfo.Builder().name(stringArray[0]).create());
        FeminizationUtil.defectSelections.add(1, new CharacterSelectionInfo.Builder().name(stringArray[3]).corpseImg("feminizationResources/images/characters/defect-2/corpse.png").atlas("feminizationResources/images/characters/defect-2/idle/skeleton.atlas").json("feminizationResources/images/characters/defect-2/idle/skeleton.json").canHalfHealth(true).create());
        FeminizationUtil.watcherSelections.add(0, new CharacterSelectionInfo.Builder().name(stringArray[0]).create());
        FeminizationUtil.watcherSelections.add(1, new CharacterSelectionInfo.Builder().name(stringArray[4]).atlas("feminizationResources/images/characters/watcher-2/idle/skeleton.atlas").json("feminizationResources/images/characters/watcher-2/idle/skeleton.json").customAnim(new CharacterSelectionInfo.CharacterRunnable(){

            @Override
            public void run() {
                if (!(this.character instanceof Watcher)) {
                    return;
                }
                Watcher watcher = (Watcher)this.character;
                try {
                    Field field = SuperclassFinder.getSuperclassField(watcher.getClass(), (String)"eyeAtlas");
                    Field field2 = SuperclassFinder.getSuperclassField(watcher.getClass(), (String)"eyeSkeleton");
                    Field field3 = SuperclassFinder.getSuperclassField(watcher.getClass(), (String)"eyeStateData");
                    field.setAccessible(true);
                    field2.setAccessible(true);
                    field3.setAccessible(true);
                    field.set(watcher, new TextureAtlas(Gdx.files.internal("feminizationResources/images/characters/watcher-2/eye_anim/skeleton.atlas")));
                    TextureAtlas textureAtlas = (TextureAtlas)field.get(watcher);
                    SkeletonJson skeletonJson = new SkeletonJson(textureAtlas);
                    skeletonJson.setScale(Settings.scale / 1.0f);
                    SkeletonData skeletonData = skeletonJson.readSkeletonData(Gdx.files.internal("feminizationResources/images/characters/watcher-2/eye_anim/skeleton.json"));
                    field2.set(watcher, new Skeleton(skeletonData));
                    Skeleton skeleton = (Skeleton)field2.get(watcher);
                    skeleton.setColor(Color.WHITE);
                    field3.set(watcher, new AnimationStateData(skeletonData));
                    AnimationStateData animationStateData = (AnimationStateData)field3.get(watcher);
                    watcher.eyeState = new AnimationState(animationStateData);
                    animationStateData.setDefaultMix(0.2f);
                    watcher.eyeState.setAnimation(0, "None", true);
                    Field field4 = SuperclassFinder.getSuperclassField(watcher.getClass(), (String)"eyeBone");
                    Field field5 = SuperclassFinder.getSuperclassField(watcher.getClass(), (String)"skeleton");
                    field4.setAccessible(true);
                    field5.setAccessible(true);
                    Skeleton skeleton2 = (Skeleton)field5.get(watcher);
                    field4.set(watcher, skeleton2.findBone("eye_anchor"));
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }).canHalfHealth(false).create());
    }
}

