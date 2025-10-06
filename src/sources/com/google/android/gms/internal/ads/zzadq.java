package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzadq {
    public static int zza(int i2) {
        int i3 = 0;
        while (i2 > 0) {
            i2 >>>= 1;
            i3++;
        }
        return i3;
    }

    public static zzcb zzb(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            int i3 = zzfs.zza;
            String[] split = str.split(C7198a.i.f17663b, 2);
            if (split.length != 2) {
                zzez.zzf("VorbisUtil", "Failed to parse Vorbis comment: ".concat(String.valueOf(str)));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(zzafg.zzb(new zzfj(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    zzez.zzg("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new zzagt(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzcb(arrayList);
    }

    public static zzadn zzc(zzfj zzfjVar, boolean z, boolean z2) throws zzcf {
        if (z) {
            zzd(3, zzfjVar, false);
        }
        String zzy = zzfjVar.zzy((int) zzfjVar.zzr(), zzftl.zzc);
        int length = zzy.length();
        long zzr = zzfjVar.zzr();
        String[] strArr = new String[(int) zzr];
        int i2 = length + 15;
        for (int i3 = 0; i3 < zzr; i3++) {
            String zzy2 = zzfjVar.zzy((int) zzfjVar.zzr(), zzftl.zzc);
            strArr[i3] = zzy2;
            i2 = i2 + 4 + zzy2.length();
        }
        if (z2 && (zzfjVar.zzl() & 1) == 0) {
            throw zzcf.zza("framing bit expected to be set", null);
        }
        return new zzadn(zzy, strArr, i2 + 1);
    }

    public static boolean zzd(int i2, zzfj zzfjVar, boolean z) throws zzcf {
        if (zzfjVar.zza() < 7) {
            if (z) {
                return false;
            }
            throw zzcf.zza("too short header: " + zzfjVar.zza(), null);
        }
        if (zzfjVar.zzl() != i2) {
            if (z) {
                return false;
            }
            throw zzcf.zza("expected header type ".concat(String.valueOf(Integer.toHexString(i2))), null);
        }
        if (zzfjVar.zzl() == 118 && zzfjVar.zzl() == 111 && zzfjVar.zzl() == 114 && zzfjVar.zzl() == 98 && zzfjVar.zzl() == 105 && zzfjVar.zzl() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw zzcf.zza("expected characters 'vorbis'", null);
    }
}
