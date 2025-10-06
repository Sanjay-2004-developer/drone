package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzaca {
    public final String zza;

    private zzaca(int i2, int i3, String str) {
        this.zza = str;
    }

    public static zzaca zza(zzfj zzfjVar) {
        String str;
        zzfjVar.zzH(2);
        int zzl = zzfjVar.zzl();
        int i2 = zzl >> 1;
        int i3 = zzl & 1;
        int zzl2 = zzfjVar.zzl() >> 3;
        if (i2 == 4 || i2 == 5 || i2 == 7) {
            str = "dvhe";
        } else if (i2 == 8) {
            str = "hev1";
        } else {
            if (i2 != 9) {
                return null;
            }
            str = "avc3";
        }
        int i4 = zzl2 | (i3 << 5);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i2);
        sb.append(i4 >= 10 ? "." : ".0");
        sb.append(i4);
        return new zzaca(i2, i4, sb.toString());
    }
}
