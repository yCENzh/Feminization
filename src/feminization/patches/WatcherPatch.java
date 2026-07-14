/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  basemod.helpers.SuperclassFinder
 *  com.esotericsoftware.spine.AnimationState$TrackEntry
 *  com.esotericsoftware.spine.Skeleton
 *  com.evacipated.cardcrawl.modthespire.lib.SpirePatch
 *  com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch
 *  com.megacrit.cardcrawl.cards.DamageInfo
 *  com.megacrit.cardcrawl.characters.AbstractPlayer
 *  com.megacrit.cardcrawl.characters.Watcher
 *  javassist.CannotCompileException
 *  javassist.expr.ExprEditor
 *  javassist.expr.MethodCall
 */
package feminization.patches;

import com.esotericsoftware.spine.AnimationState;
import com.esotericsoftware.spine.Skeleton;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.characters.Watcher;
import feminization.FeminizationMod;
import feminization.utils.FeminizationUtil;
import javassist.CannotCompileException;
import javassist.expr.ExprEditor;
import javassist.expr.MethodCall;

public class WatcherPatch {

    @SpirePatch(clz=Watcher.class, method="damage")
    public static class damage {
        public static ExprEditor Instrument() {
            return new ExprEditor(){

                public void edit(MethodCall methodCall) throws CannotCompileException {
                    if (FeminizationUtil.watcherSelected > 0 && methodCall.getClassName().equals(AnimationState.TrackEntry.class.getName()) && methodCall.getMethodName().equals("setTime")) {
                        methodCall.replace("{$proceed(0.0f);}");
                    }
                }
            };
        }
    }

    @SpirePatch(clz=Watcher.class, method="damage")
    public static class damage2 {
        @SpirePostfixPatch
        public static void postfix(Watcher watcher, DamageInfo damageInfo) throws Exception {
            if (!FeminizationMod.activeH) {
                return;
            }
            if (!FeminizationUtil.watcherSelections.get((int)FeminizationUtil.watcherSelected).canHalfHealth) {
                return;
            }
            if (watcher.currentHealth * 2 <= watcher.maxHealth) {
                Skeleton skeleton = FeminizationUtil.getField(watcher, "skeleton");
                skeleton.setSkin("damaged");
            }
        }
    }

    @SpirePatch(clz=AbstractPlayer.class, method="heal")
    public static class heal {
        @SpirePostfixPatch
        public static void postfix(AbstractPlayer abstractPlayer, int n) throws Exception {
            if (!(abstractPlayer instanceof Watcher)) {
                return;
            }
            if (!FeminizationUtil.watcherSelections.get((int)FeminizationUtil.watcherSelected).canHalfHealth) {
                return;
            }
            if (abstractPlayer.currentHealth * 2 > abstractPlayer.maxHealth) {
                Skeleton skeleton = FeminizationUtil.getField(abstractPlayer, "skeleton");
                skeleton.setSkin("default");
            }
        }
    }
}

