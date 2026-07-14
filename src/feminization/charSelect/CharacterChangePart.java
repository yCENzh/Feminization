package feminization.charSelect;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.Hitbox;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.helpers.input.InputHelper;
import com.megacrit.cardcrawl.screens.charSelect.CharacterOption;
import feminization.FeminizationMod;
import feminization.utils.CharacterSelectionInfo;

import java.util.ArrayList;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public class CharacterChangePart {
    private final ArrayList<CharacterSelectionInfo> selections;
    private final String defaultPortrait;
    private final boolean hasNsfw;
    private final IntSupplier getSelected;
    private final IntConsumer setSelected;

    private float infoX = 200.0f * Settings.scale;
    private float infoY = (float)Settings.HEIGHT / 2.0f;
    private Hitbox lastBox = new Hitbox(80.0f * Settings.scale, 80.0f * Settings.scale);
    private Hitbox nextBox;
    private boolean changeImg = true;

    public CharacterChangePart(ArrayList<CharacterSelectionInfo> selections, String defaultPortrait, boolean hasNsfw, IntSupplier getSelected, IntConsumer setSelected) {
        this.selections = selections;
        this.defaultPortrait = defaultPortrait;
        this.hasNsfw = hasNsfw;
        this.getSelected = getSelected;
        this.setSelected = setSelected;

        this.lastBox.move(this.infoX, this.infoY + 272.0f * Settings.scale);
        this.nextBox = new Hitbox(80.0f * Settings.scale, 80.0f * Settings.scale);
        this.nextBox.move(this.infoX + 250.0f * Settings.scale, this.infoY + 272.0f * Settings.scale);
    }

    public void update(CharacterOption characterOption) {
        this.updateButton(this.lastBox);
        this.updateButton(this.nextBox);
        if (this.lastBox.clicked) {
            this.lastBox.clicked = false;
            this.setSelected.accept(this.getSelected.getAsInt() - 1);
            this.changeSelected(characterOption);
        }
        if (this.nextBox.clicked) {
            this.nextBox.clicked = false;
            this.setSelected.accept(this.getSelected.getAsInt() + 1);
            this.changeSelected(characterOption);
        }
        if (this.changeImg) {
            CharacterSelectionInfo info = this.selections.get(this.getSelected.getAsInt());
            if (this.hasNsfw && FeminizationMod.activeH && info.bgCharImgNsfw != null) {
                CardCrawlGame.mainMenuScreen.charSelectScreen.bgCharImg = ImageMaster.loadImage(info.bgCharImgNsfw);
            } else if (info.bgCharImg != null) {
                CardCrawlGame.mainMenuScreen.charSelectScreen.bgCharImg = ImageMaster.loadImage(info.bgCharImg);
            }
            this.changeImg = false;
        }
    }

    private void updateButton(Hitbox hitbox) {
        hitbox.update();
        if (hitbox.justHovered) {
            CardCrawlGame.sound.playA("UI_HOVER", -0.3f);
        }
        if (InputHelper.justClickedLeft && hitbox.hovered) {
            CardCrawlGame.sound.playA("UI_CLICK_1", -0.4f);
            hitbox.clickStarted = true;
        }
    }

    private void changeSelected(CharacterOption characterOption) {
        int n = this.selections.size();
        int current = this.getSelected.getAsInt();
        if (current < 0) {
            current += n;
            this.setSelected.accept(current);
        } else if (current >= n) {
            current -= n;
            this.setSelected.accept(current);
        }
        CharacterSelectionInfo info = this.selections.get(current);
        if (this.hasNsfw && FeminizationMod.activeH && info.bgCharImgNsfw != null) {
            CardCrawlGame.mainMenuScreen.charSelectScreen.bgCharImg = ImageMaster.loadImage(info.bgCharImgNsfw);
        } else if (info.bgCharImg != null) {
            CardCrawlGame.mainMenuScreen.charSelectScreen.bgCharImg = ImageMaster.loadImage(info.bgCharImg);
        } else {
            CardCrawlGame.mainMenuScreen.charSelectScreen.bgCharImg = ImageMaster.loadImage(this.defaultPortrait);
        }
        characterOption.c.doCharSelectScreenSelectEffect();
    }

    public void disable() {
        this.changeImg = true;
    }

    public void render(SpriteBatch spriteBatch) {
        spriteBatch.draw(ImageMaster.POPUP_ARROW, this.lastBox.cX - 40.0f, this.lastBox.cY - 40.0f, 20.0f, 20.0f, 80.0f, 80.0f, Settings.scale, Settings.scale, 0.0f, 0, 0, 256, 256, false, false);
        if (this.lastBox.hovered) {
            spriteBatch.setBlendFunction(770, 1);
            spriteBatch.setColor(new Color(1.0f, 1.0f, 1.0f, 0.5f));
            spriteBatch.draw(ImageMaster.POPUP_ARROW, this.lastBox.cX - 40.0f, this.lastBox.cY - 40.0f, 20.0f, 20.0f, 80.0f, 80.0f, Settings.scale, Settings.scale, 0.0f, 0, 0, 256, 256, false, false);
            spriteBatch.setColor(Color.WHITE);
            spriteBatch.setBlendFunction(770, 771);
        }
        FontHelper.renderSmartText(spriteBatch, FontHelper.buttonLabelFont, this.selections.get(this.getSelected.getAsInt()).name, this.infoX + 50.0f * Settings.scale, this.infoY + 280.0f * Settings.scale, 10000.0f, 40.0f * Settings.scale, Settings.CREAM_COLOR, 1.0f);
        spriteBatch.draw(ImageMaster.POPUP_ARROW, this.nextBox.cX - 40.0f, this.nextBox.cY - 40.0f, 20.0f, 20.0f, 80.0f, 80.0f, Settings.scale, Settings.scale, 0.0f, 0, 0, 256, 256, true, false);
        if (this.nextBox.hovered) {
            spriteBatch.setBlendFunction(770, 1);
            spriteBatch.setColor(new Color(1.0f, 1.0f, 1.0f, 0.5f));
            spriteBatch.draw(ImageMaster.POPUP_ARROW, this.nextBox.cX - 40.0f, this.nextBox.cY - 40.0f, 20.0f, 20.0f, 80.0f, 80.0f, Settings.scale, Settings.scale, 0.0f, 0, 0, 256, 256, true, false);
            spriteBatch.setColor(Color.WHITE);
            spriteBatch.setBlendFunction(770, 771);
        }
    }
}
