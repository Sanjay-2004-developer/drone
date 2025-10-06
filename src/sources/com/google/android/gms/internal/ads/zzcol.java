package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.cooingdv.rcufo.tools.IConstants;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzcol implements zzcof {
    private final zzdwn zza;

    zzcol(zzdwn zzdwnVar) {
        this.zza = zzdwnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcof
    public final void zza(Map map) {
        char c2;
        String str = (String) map.get(IConstants.GESTURE);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 97520651) {
            if (hashCode == 109399814 && str.equals("shake")) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str.equals("flick")) {
                c2 = 1;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            this.zza.zzl(zzdwj.SHAKE);
        } else if (c2 != 1) {
            this.zza.zzl(zzdwj.NONE);
        } else {
            this.zza.zzl(zzdwj.FLICK);
        }
    }
}
