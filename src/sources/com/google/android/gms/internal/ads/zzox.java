package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.C7198a;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzox {
    public static final zzox zza = new zzox(new int[]{2}, 10);
    private static final zzfwu zzb = zzfwu.zzo(2, 5, 6);
    private static final zzfwx zzc;
    private final int[] zzd;
    private final int zze;

    static {
        zzfww zzfwwVar = new zzfww();
        zzfwwVar.zza(5, 6);
        zzfwwVar.zza(17, 6);
        zzfwwVar.zza(7, 6);
        zzfwwVar.zza(30, 10);
        zzfwwVar.zza(18, 6);
        zzfwwVar.zza(6, 8);
        zzfwwVar.zza(8, 8);
        zzfwwVar.zza(14, 8);
        zzc = zzfwwVar.zzc();
    }

    public zzox(int[] iArr, int i2) {
        int[] copyOf = Arrays.copyOf(iArr, 1);
        this.zzd = copyOf;
        Arrays.sort(copyOf);
        this.zze = 10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzox)) {
            return false;
        }
        zzox zzoxVar = (zzox) obj;
        if (!Arrays.equals(this.zzd, zzoxVar.zzd)) {
            return false;
        }
        int i2 = zzoxVar.zze;
        return true;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.zzd) * 31) + 10;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=10, supportedEncodings=" + Arrays.toString(this.zzd) + C7198a.i.f17669e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x009e, code lost:
    
        if (r6 != 5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0040, code lost:
    
        if (zzc(30) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair zza(com.google.android.gms.internal.ads.zzam r9) {
        /*
            r8 = this;
            java.lang.String r0 = r9.zzm
            r0.getClass()
            java.lang.String r1 = r9.zzj
            int r0 = com.google.android.gms.internal.ads.zzce.zza(r0, r1)
            com.google.android.gms.internal.ads.zzfwx r1 = com.google.android.gms.internal.ads.zzox.zzc
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r2 = r1.containsKey(r2)
            if (r2 != 0) goto L19
            goto Lc9
        L19:
            r2 = 7
            r3 = 6
            r4 = 8
            r5 = 18
            if (r0 != r5) goto L2b
            boolean r0 = r8.zzc(r5)
            if (r0 != 0) goto L29
            r0 = 6
            goto L43
        L29:
            r0 = 18
        L2b:
            if (r0 != r4) goto L38
            boolean r0 = r8.zzc(r4)
            if (r0 == 0) goto L36
            r0 = 8
            goto L38
        L36:
            r0 = 7
            goto L43
        L38:
            r6 = 30
            if (r0 != r6) goto L43
            boolean r6 = r8.zzc(r6)
            if (r6 != 0) goto L43
            goto L36
        L43:
            boolean r6 = r8.zzc(r0)
            if (r6 == 0) goto Lc9
            int r6 = r9.zzz
            r7 = -1
            if (r6 == r7) goto L64
            if (r0 != r5) goto L51
            goto L64
        L51:
            java.lang.String r9 = r9.zzm
            java.lang.String r1 = "audio/vnd.dts.uhd;profile=p2"
            boolean r9 = r9.equals(r1)
            r1 = 10
            if (r9 == 0) goto L61
            if (r6 <= r1) goto L8c
            goto Lc9
        L61:
            if (r6 <= r1) goto L8c
            goto Lc9
        L64:
            int r9 = r9.zzA
            if (r9 != r7) goto L6b
            r9 = 48000(0xbb80, float:6.7262E-41)
        L6b:
            int r5 = com.google.android.gms.internal.ads.zzfs.zza
            r6 = 29
            if (r5 < r6) goto L76
            int r6 = com.google.android.gms.internal.ads.zzow.zza(r0, r9)
            goto L8c
        L76:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r5 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r9 = r1.getOrDefault(r9, r5)
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            int r6 = r9.intValue()
        L8c:
            int r9 = com.google.android.gms.internal.ads.zzfs.zza
            r1 = 28
            if (r9 > r1) goto La1
            if (r6 != r2) goto L97
            r3 = 8
            goto La2
        L97:
            r9 = 3
            if (r6 == r9) goto La2
            r9 = 4
            if (r6 == r9) goto La2
            r9 = 5
            if (r6 != r9) goto La1
            goto La2
        La1:
            r3 = r6
        La2:
            int r9 = com.google.android.gms.internal.ads.zzfs.zza
            r1 = 26
            if (r9 > r1) goto Lb6
            java.lang.String r9 = "fugu"
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfs.zzb
            boolean r9 = r9.equals(r1)
            if (r9 == 0) goto Lb6
            r9 = 1
            if (r3 != r9) goto Lb6
            r3 = 2
        Lb6:
            int r9 = com.google.android.gms.internal.ads.zzfs.zzg(r3)
            if (r9 == 0) goto Lc9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            android.util.Pair r9 = android.util.Pair.create(r0, r9)
            return r9
        Lc9:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzox.zza(com.google.android.gms.internal.ads.zzam):android.util.Pair");
    }

    public final boolean zzc(int i2) {
        return Arrays.binarySearch(this.zzd, i2) >= 0;
    }
}
