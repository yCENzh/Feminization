/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.esotericsoftware.spine.AnimationStateData
 *  com.megacrit.cardcrawl.characters.AbstractPlayer
 */
package feminization.utils;

import com.esotericsoftware.spine.AnimationStateData;
import com.megacrit.cardcrawl.characters.AbstractPlayer;

public class CharacterSelectionInfo {
    public String id = "";
    public String name;
    public String bgCharImg;
    public String bgCharImgNsfw;
    public String shoulderImg;
    public String shoulder2Img;
    public String corpseImg;
    public String atlas;
    public String json;
    public boolean canHalfHealth;
    public CharacterRunnable customAnim = null;

    public static class Builder {
        CharacterSelectionInfo info = new CharacterSelectionInfo();

        public CharacterSelectionInfo create() {
            return this.info;
        }

        public Builder id(String string) {
            this.info.id = string;
            return this;
        }

        public Builder name(String string) {
            this.info.name = string;
            return this;
        }

        public Builder bgCharImg(String string) {
            this.info.bgCharImg = string;
            return this;
        }

        public Builder bgCharImgNsfw(String string) {
            this.info.bgCharImgNsfw = string;
            return this;
        }

        public Builder shoulderImg(String string) {
            this.info.shoulderImg = string;
            return this;
        }

        public Builder shoulder2Img(String string) {
            this.info.shoulder2Img = string;
            return this;
        }

        public Builder corpseImg(String string) {
            this.info.corpseImg = string;
            return this;
        }

        public Builder atlas(String string) {
            this.info.atlas = string;
            return this;
        }

        public Builder json(String string) {
            this.info.json = string;
            return this;
        }

        public Builder canHalfHealth(boolean bl) {
            this.info.canHalfHealth = bl;
            return this;
        }

        public Builder customAnim(CharacterRunnable characterRunnable) {
            this.info.customAnim = characterRunnable;
            return this;
        }
    }

    public static class CharacterRunnable
    implements Runnable {
        public AbstractPlayer character;
        public AnimationStateData stateData;

        @Override
        public void run() {
        }
    }
}

