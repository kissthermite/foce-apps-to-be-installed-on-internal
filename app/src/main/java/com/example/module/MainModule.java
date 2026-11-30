package com.kissthermite.forceinternal;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.IXposedHookLoadPackage;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

import java.lang.reflect.Field;
import java.util.List;

public class MainModule implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        if (!"android".equals(lpparam.packageName)) return;

        try {
            XposedHelpers.findAndHookMethod(
                "com.android.server.pm.PackageManagerService",
                lpparam.classLoader,
                "installPackageLI",
                "com.android.server.pm.PackageManagerService$InstallArgs",
                "com.android.server.pm.PackageManagerService$PackageInstalledInfo",
                new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam p) {
                        forceInternal(p.args[0]);
                    }
                });
        } catch (Throwable ignored) {}

        try {
            XposedHelpers.findAndHookMethod(
                "com.android.server.pm.PackageManagerService",
                lpparam.classLoader,
                "installPackagesLI",
                List.class,
                new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam p) {
                        for (Object req : (List<?>) p.args[0]) {
                            try {
                                Object args = XposedHelpers.getObjectField(req, "args");
                                forceInternal(args);
                            } catch (Throwable ignored) {}
                        }
                    }
                });
        } catch (Throwable ignored) {}
    }

    private void forceInternal(Object installArgs) {
        try {
            Field f = installArgs.getClass().getDeclaredField("volumeUuid");
            f.setAccessible(true);
            f.set(installArgs, null);
        } catch (Throwable ignored) {}
    }
}   
