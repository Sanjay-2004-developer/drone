package com.iab.omid.library.amazon.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.iab.omid.library.amazon.adsession.DeviceCategory;
import com.iab.omid.library.amazon.adsession.OutputDeviceStatus;

/* renamed from: com.iab.omid.library.amazon.utils.e */
/* loaded from: classes3.dex */
public class C6529e {

    /* renamed from: a */
    private static OutputDeviceStatus f13689a = OutputDeviceStatus.UNKNOWN;

    /* renamed from: com.iab.omid.library.amazon.utils.e$a */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            OutputDeviceStatus outputDeviceStatus;
            if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                if (intExtra == 0) {
                    outputDeviceStatus = OutputDeviceStatus.NOT_DETECTED;
                } else if (intExtra != 1) {
                    return;
                } else {
                    outputDeviceStatus = OutputDeviceStatus.UNKNOWN;
                }
                OutputDeviceStatus unused = C6529e.f13689a = outputDeviceStatus;
            }
        }
    }

    /* renamed from: a */
    public static OutputDeviceStatus m19135a() {
        return C6525a.m19106a() != DeviceCategory.CTV ? OutputDeviceStatus.UNKNOWN : f13689a;
    }

    /* renamed from: a */
    public static void m19137a(Context context) {
        context.registerReceiver(new a(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }
}
