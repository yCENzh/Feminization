/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  basemod.helpers.SuperclassFinder
 */
package feminization.utils;

import basemod.helpers.SuperclassFinder;
import feminization.utils.CharacterSelectionInfo;
import java.lang.reflect.Field;
import java.util.ArrayList;

public class FeminizationUtil {
    public static int ironcladSelected = 1;
    public static int silentSelected = 1;
    public static int defectSelected = 1;
    public static int watcherSelected = 1;
    public static ArrayList<CharacterSelectionInfo> ironcladSelections = new ArrayList();
    public static ArrayList<CharacterSelectionInfo> silentSelections = new ArrayList();
    public static ArrayList<CharacterSelectionInfo> defectSelections = new ArrayList();
    public static ArrayList<CharacterSelectionInfo> watcherSelections = new ArrayList();
    public static String ironcladId = "";
    public static String watcherId = "";

    public static <T> T getField(Object object, String string) throws Exception {
        Field field = SuperclassFinder.getSuperclassField(object.getClass(), (String)string);
        field.setAccessible(true);
        return (T)field.get(object);
    }
}

