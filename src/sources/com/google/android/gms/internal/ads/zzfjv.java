package com.google.android.gms.internal.ads;

import android.content.Context;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzfjv {
    public static zzfjw zza(Context context, int i2) {
        boolean booleanValue;
        if (zzfkk.zza()) {
            int i3 = i2 - 2;
            if (i3 != 20 && i3 != 21) {
                switch (i3) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        booleanValue = ((Boolean) zzbeo.zzc.zze()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        booleanValue = ((Boolean) zzbeo.zzd.zze()).booleanValue();
                        break;
                    case 5:
                        booleanValue = ((Boolean) zzbeo.zzb.zze()).booleanValue();
                        break;
                }
            } else {
                booleanValue = ((Boolean) zzbeo.zze.zze()).booleanValue();
            }
            if (booleanValue) {
                return new zzfjy(context, i2);
            }
        }
        return new zzfkt();
    }

    public static zzfjw zzb(Context context, int i2, int i3, com.google.android.gms.ads.internal.client.zzl zzlVar) {
        zzfjw zza = zza(context, i2);
        if (zza instanceof zzfjy) {
            zza.zzh();
            zza.zzm(i3);
            if (zzfkg.zze(zzlVar.zzp)) {
                zza.zze(zzlVar.zzp);
            }
        }
        return zza;
    }
}
