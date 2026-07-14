/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  basemod.BaseMod
 *  basemod.IUIElement
 *  basemod.ModLabeledToggleButton
 *  basemod.ModPanel
 *  basemod.interfaces.EditCharactersSubscriber
 *  basemod.interfaces.EditStringsSubscriber
 *  basemod.interfaces.ISubscriber
 *  basemod.interfaces.PostInitializeSubscriber
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.graphics.Texture
 *  com.evacipated.cardcrawl.modthespire.lib.SpireConfig
 *  com.evacipated.cardcrawl.modthespire.lib.SpireInitializer
 *  com.megacrit.cardcrawl.core.CardCrawlGame
 *  com.megacrit.cardcrawl.core.Settings
 *  com.megacrit.cardcrawl.helpers.FontHelper
 *  com.megacrit.cardcrawl.localization.UIStrings
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package feminization;

import basemod.BaseMod;
import basemod.IUIElement;
import basemod.ModLabeledToggleButton;
import basemod.ModPanel;
import basemod.interfaces.EditStringsSubscriber;
import basemod.interfaces.ISubscriber;
import basemod.interfaces.PostInitializeSubscriber;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import com.evacipated.cardcrawl.modthespire.lib.SpireConfig;
import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.localization.UIStrings;
import feminization.helper.FeminizationHelper;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SpireInitializer
public class FeminizationMod
implements PostInitializeSubscriber,
EditStringsSubscriber {
    public static final Logger logger = LogManager.getLogger((String)FeminizationMod.class.getName());
    public static boolean activeH;

    private static String getModId() {
        try {
            return getJson().getString("modid", "Feminization");
        } catch (Exception e) {
            return "Feminization";
        }
    }

    private static String getAuthor() {
        try {
            JsonValue list = getJson().get("author_list");
            StringBuilder sb = new StringBuilder();
            for (JsonValue child = list.child; child != null; child = child.next) {
                if (sb.length() > 0) sb.append(", ");
                sb.append(child.asString());
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    private static String getDescription() {
        try {
            return getJson().getString("description", "");
        } catch (Exception e) {
            return "";
        }
    }

    private static JsonValue getJson() {
        return new JsonReader().parse(Gdx.files.internal("ModTheSpire.json"));
    }

    public static void initialize() {
        FeminizationMod feminizationMod = new FeminizationMod();
    }

    public FeminizationMod() {
        BaseMod.subscribe((ISubscriber)this);
    }

    public void receivePostInitialize() {
        FeminizationHelper.addCharacterSkins();
        try {
            this.CreatePanel();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void CreatePanel() throws IOException {
        UIStrings uIStrings = CardCrawlGame.languagePack.getUIString("Main_Feminization");
        String[] stringArray = uIStrings.TEXT;
        SpireConfig spireConfig = new SpireConfig(getModId(), "Common");
        activeH = spireConfig.getBool("activeH");
        ModPanel modPanel = new ModPanel();
        ModLabeledToggleButton modLabeledToggleButton = new ModLabeledToggleButton(stringArray[0], 400.0f, 700.0f, Settings.CREAM_COLOR, FontHelper.charDescFont, activeH, modPanel, modLabel -> {}, modToggleButton -> {
            activeH = modToggleButton.enabled;
            spireConfig.setBool("activeH", activeH);
            CardCrawlGame.mainMenuScreen.optionPanel.effects.clear();
            try {
                spireConfig.save();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        });
        modPanel.addUIElement((IUIElement)modLabeledToggleButton);
        Texture texture = new Texture(Gdx.files.internal("feminizationResources/images/feminization.png"));
        BaseMod.registerModBadge((Texture)texture, (String)getModId(), (String)getAuthor(), (String)getDescription(), (ModPanel)modPanel);
    }

    public void receiveEditStrings() {
        FeminizationHelper.addStrings();
    }
}

