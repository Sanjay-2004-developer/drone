package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.p312c.C7354f;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzfpg implements zzfnw {
    private final Object zza;
    private final zzfph zzb;
    private final zzfps zzc;
    private final zzfnt zzd;

    zzfpg(Object obj, zzfph zzfphVar, zzfps zzfpsVar, zzfnt zzfntVar) {
        this.zza = obj;
        this.zzb = zzfphVar;
        this.zzc = zzfpsVar;
        this.zzd = zzfntVar;
    }

    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzaqp zza = zzaqq.zza();
        zza.zzc(5);
        zza.zza(zzgve.zzv(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzaqq) zza.zzal()).zzax(), 11);
    }

    private final synchronized byte[] zzj(Map map, Map map2) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e2) {
            this.zzd.zzc(2007, System.currentTimeMillis() - currentTimeMillis, e2);
            return null;
        }
        return (byte[]) this.zza.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.zza, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzfnw
    public final synchronized String zza(Context context, String str, String str2, View view, Activity activity) {
        Map zza;
        zza = this.zzc.zza();
        zza.put(C7354f.f19060a, ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
        zza.put("ctx", context);
        zza.put("cs", str2);
        zza.put("aid", null);
        zza.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        zza.put("act", activity);
        return zzi(zzj(null, zza));
    }

    @Override // com.google.android.gms.internal.ads.zzfnw
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map zzc;
        zzc = this.zzc.zzc();
        zzc.put(C7354f.f19060a, ApsMetricsDataMap.APSMETRICS_FIELD_VERSION);
        zzc.put("ctx", context);
        zzc.put("aid", null);
        zzc.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        zzc.put("act", activity);
        return zzi(zzj(null, zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfnw
    public final synchronized String zzc(Context context, String str) {
        Map zzb;
        zzb = this.zzc.zzb();
        zzb.put(C7354f.f19060a, "q");
        zzb.put("ctx", context);
        zzb.put("aid", null);
        return zzi(zzj(null, zzb));
    }

    @Override // com.google.android.gms.internal.ads.zzfnw
    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzfpq {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            hashMap.put(ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Throwable());
            hashMap.put("aid", null);
            hashMap.put("evt", motionEvent);
            this.zza.getClass().getDeclaredMethod("he", Map.class).invoke(this.zza, hashMap);
            this.zzd.zzd(3003, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e2) {
            throw new zzfpq(2005, e2);
        }
    }

    public final synchronized int zze() throws zzfpq {
        try {
        } catch (Exception e2) {
            throw new zzfpq(2006, e2);
        }
        return ((Integer) this.zza.getClass().getDeclaredMethod("lcs", new Class[0]).invoke(this.zza, new Object[0])).intValue();
    }

    final zzfph zzf() {
        return this.zzb;
    }

    public final synchronized void zzg() throws zzfpq {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.zza.getClass().getDeclaredMethod("close", new Class[0]).invoke(this.zza, new Object[0]);
            this.zzd.zzd(3001, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e2) {
            throw new zzfpq(2003, e2);
        }
    }

    final synchronized boolean zzh() throws zzfpq {
        try {
        } catch (Exception e2) {
            throw new zzfpq(2001, e2);
        }
        return ((Boolean) this.zza.getClass().getDeclaredMethod(C7198a.a.f17408e, new Class[0]).invoke(this.zza, new Object[0])).booleanValue();
    }
}
