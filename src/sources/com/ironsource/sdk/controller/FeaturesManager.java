package com.ironsource.sdk.controller;

import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FeaturesManager {

    /* renamed from: c */
    private static volatile FeaturesManager f17770c = null;

    /* renamed from: d */
    private static final String f17771d = "debugMode";

    /* renamed from: a */
    private Map<String, ?> f17772a;

    /* renamed from: b */
    private final ArrayList<String> f17773b = new C7204a();

    /* renamed from: com.ironsource.sdk.controller.FeaturesManager$a */
    class C7204a extends ArrayList<String> {
        C7204a() {
            add(C7198a.d.f17464f);
            add(C7198a.d.f17463e);
            add(C7198a.d.f17465g);
            add(C7198a.d.f17466h);
            add(C7198a.d.f17467i);
            add(C7198a.d.f17468j);
            add(C7198a.d.f17469k);
            add(C7198a.d.f17470l);
            add(C7198a.d.f17471m);
        }
    }

    private FeaturesManager() {
        if (f17770c != null) {
            throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
        }
        this.f17772a = new HashMap();
    }

    public static FeaturesManager getInstance() {
        if (f17770c == null) {
            synchronized (FeaturesManager.class) {
                if (f17770c == null) {
                    f17770c = new FeaturesManager();
                }
            }
        }
        return f17770c;
    }

    /* renamed from: a */
    ArrayList<String> m23084a() {
        return new ArrayList<>(this.f17773b);
    }

    public JSONObject getDataManagerConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return networkConfiguration.has(C7198a.a.f17406c) ? networkConfiguration.optJSONObject(C7198a.a.f17406c) : new JSONObject();
    }

    public int getDebugMode() {
        Integer num = 0;
        try {
            if (this.f17772a.containsKey("debugMode")) {
                num = (Integer) this.f17772a.get("debugMode");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int getInitRecoverTrials() {
        JSONObject optJSONObject = SDKUtils.getNetworkConfiguration().optJSONObject(C7198a.a.f17408e);
        if (optJSONObject != null) {
            return optJSONObject.optInt(C7198a.a.f17407d, 0);
        }
        return 0;
    }

    public void updateDebugConfigurations(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f17772a = map;
    }
}
