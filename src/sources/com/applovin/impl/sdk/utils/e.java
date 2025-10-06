package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Bundle;

/* loaded from: classes.dex */
public class e {
    private static e aVw;
    private static final Object aVx = new Object();
    private final boolean aVA;
    private final Bundle aVy;
    private final int aVz;

    public static e X(Context context) {
        e eVar;
        synchronized (aVx) {
            if (aVw == null) {
                aVw = new e(context);
            }
            eVar = aVw;
        }
        return eVar;
    }

    private e(Context context) {
        boolean z;
        Bundle bundle = null;
        try {
            try {
                bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException e2) {
                com.applovin.impl.sdk.x.e("AndroidManifest", "Failed to get meta data.", e2);
            }
            int i2 = 0;
            try {
                XmlResourceParser openXmlResourceParser = context.getAssets().openXmlResourceParser("AndroidManifest.xml");
                int eventType = openXmlResourceParser.getEventType();
                int i3 = 0;
                z = false;
                do {
                    if (2 == eventType) {
                        try {
                            if (openXmlResourceParser.getName().equals("application")) {
                                for (int i4 = 0; i4 < openXmlResourceParser.getAttributeCount(); i4++) {
                                    String attributeName = openXmlResourceParser.getAttributeName(i4);
                                    String attributeValue = openXmlResourceParser.getAttributeValue(i4);
                                    if (attributeName.equals("networkSecurityConfig")) {
                                        i3 = Integer.valueOf(attributeValue.substring(1)).intValue();
                                    } else if (attributeName.equals("usesCleartextTraffic")) {
                                        z = Boolean.valueOf(attributeValue).booleanValue();
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            i2 = i3;
                            try {
                                com.applovin.impl.sdk.x.e("AndroidManifest", "Failed to parse AndroidManifest.xml.", th);
                                this.aVz = i2;
                                this.aVA = z;
                            } catch (Throwable th2) {
                                this.aVz = i2;
                                this.aVA = z;
                                throw th2;
                            }
                        }
                    }
                    eventType = openXmlResourceParser.next();
                } while (eventType != 1);
                this.aVz = i3;
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
            this.aVA = z;
        } finally {
            this.aVy = bundle;
        }
    }

    public boolean dy(String str) {
        Bundle bundle = this.aVy;
        if (bundle != null) {
            return bundle.containsKey(str);
        }
        return false;
    }

    public String L(String str, String str2) {
        Bundle bundle = this.aVy;
        return bundle != null ? bundle.getString(str, str2) : str2;
    }

    public boolean e(String str, boolean z) {
        Bundle bundle = this.aVy;
        return bundle != null ? bundle.getBoolean(str, z) : z;
    }
}
