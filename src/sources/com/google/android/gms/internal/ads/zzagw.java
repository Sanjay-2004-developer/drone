package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzagw implements zzagy {
    private final byte[] zza = new byte[8];
    private final ArrayDeque zzb = new ArrayDeque();
    private final zzahf zzc = new zzahf();
    private zzagx zzd;
    private int zze;
    private int zzf;
    private long zzg;

    private final long zzd(zzacf zzacfVar, int i2) throws IOException {
        ((zzabu) zzacfVar).zzn(this.zza, 0, i2, false);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = (j2 << 8) | (this.zza[i3] & 255);
        }
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final void zza(zzagx zzagxVar) {
        this.zzd = zzagxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagy
    public final void zzb() {
        this.zze = 0;
        this.zzb.clear();
        this.zzc.zze();
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0097, code lost:
    
        if (r0 == 1) goto L34;
     */
    @Override // com.google.android.gms.internal.ads.zzagy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzacf r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagw.zzc(com.google.android.gms.internal.ads.zzacf):boolean");
    }
}
