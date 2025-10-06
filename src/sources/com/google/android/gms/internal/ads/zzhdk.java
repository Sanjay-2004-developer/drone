package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import java.util.LinkedHashMap;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public class zzhdk {
    final LinkedHashMap zza;

    zzhdk(int i2) {
        this.zza = zzhdm.zzb(i2);
    }

    final zzhdk zza(Object obj, zzhec zzhecVar) {
        zzhdx.zza(obj, C7198a.h.f17580W);
        zzhdx.zza(zzhecVar, IronSourceConstants.EVENTS_PROVIDER);
        this.zza.put(obj, zzhecVar);
        return this;
    }
}
