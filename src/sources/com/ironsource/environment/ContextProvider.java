package com.ironsource.environment;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class ContextProvider {

    /* renamed from: d */
    private static volatile ContextProvider f14542d;

    /* renamed from: a */
    private Activity f14543a;

    /* renamed from: b */
    private Context f14544b;

    /* renamed from: c */
    private ConcurrentHashMap<String, InterfaceC6885a> f14545c = new ConcurrentHashMap<>();

    /* renamed from: com.ironsource.environment.ContextProvider$a */
    public interface InterfaceC6885a {
        void onPause(Activity activity);

        void onResume(Activity activity);
    }

    private ContextProvider() {
    }

    public static ContextProvider getInstance() {
        if (f14542d == null) {
            synchronized (ContextProvider.class) {
                if (f14542d == null) {
                    f14542d = new ContextProvider();
                }
            }
        }
        return f14542d;
    }

    public Context getApplicationContext() {
        Activity activity;
        Context context = this.f14544b;
        return (context != null || (activity = this.f14543a) == null) ? context : activity.getApplicationContext();
    }

    public Activity getCurrentActiveActivity() {
        return this.f14543a;
    }

    public void onPause(Activity activity) {
        if (activity != null) {
            Iterator<InterfaceC6885a> it = this.f14545c.values().iterator();
            while (it.hasNext()) {
                it.next().onPause(activity);
            }
        }
    }

    public void onResume(Activity activity) {
        if (activity != null) {
            this.f14543a = activity;
            Iterator<InterfaceC6885a> it = this.f14545c.values().iterator();
            while (it.hasNext()) {
                it.next().onResume(this.f14543a);
            }
        }
    }

    public void registerLifeCycleListener(InterfaceC6885a interfaceC6885a) {
        this.f14545c.put(interfaceC6885a.getClass().getSimpleName(), interfaceC6885a);
    }

    public void updateActivity(Activity activity) {
        if (activity != null) {
            this.f14543a = activity;
        }
    }

    public void updateAppContext(Context context) {
        if (context != null) {
            this.f14544b = context;
        }
    }
}
