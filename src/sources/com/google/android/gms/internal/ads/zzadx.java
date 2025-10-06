package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzadx implements zzace {
    private int zzc;
    private zzady zze;
    private long zzh;
    private zzaea zzi;
    private int zzm;
    private boolean zzn;
    private final zzfj zza = new zzfj(12);
    private final zzadw zzb = new zzadw(null);
    private zzach zzd = new zzacc();
    private zzaea[] zzg = new zzaea[0];
    private long zzk = -1;
    private long zzl = -1;
    private int zzj = -1;
    private long zzf = C7963C.TIME_UNSET;

    private final zzaea zzf(int i2) {
        for (zzaea zzaeaVar : this.zzg) {
            if (zzaeaVar.zzg(i2)) {
                return zzaeaVar;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzc(zzach zzachVar) {
        this.zzc = 0;
        this.zzd = zzachVar;
        this.zzh = -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzd(long j2, long j3) {
        this.zzh = -1L;
        this.zzi = null;
        for (zzaea zzaeaVar : this.zzg) {
            zzaeaVar.zzf(j2);
        }
        if (j2 == 0) {
            this.zzc = this.zzg.length != 0 ? 3 : 0;
        } else {
            this.zzc = 6;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final boolean zze(zzacf zzacfVar) throws IOException {
        ((zzabu) zzacfVar).zzm(this.zza.zzI(), 0, 12, false);
        this.zza.zzG(0);
        if (this.zza.zzh() != 1179011410) {
            return false;
        }
        this.zza.zzH(4);
        return this.zza.zzh() == 541677121;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    @Override // com.google.android.gms.internal.ads.zzace
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(com.google.android.gms.internal.ads.zzacf r29, com.google.android.gms.internal.ads.zzadb r30) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadx.zzb(com.google.android.gms.internal.ads.zzacf, com.google.android.gms.internal.ads.zzadb):int");
    }
}
