package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzahl implements zzace {
    public static final zzacl zza = new zzacl() { // from class: com.google.android.gms.internal.ads.zzahj
        @Override // com.google.android.gms.internal.ads.zzacl
        public final /* synthetic */ zzace[] zza(Uri uri, Map map) {
            int i2 = zzack.zza;
            zzacl zzaclVar = zzahl.zza;
            return new zzace[]{new zzahl(0)};
        }
    };
    private static final zzafy zzb = new zzafy() { // from class: com.google.android.gms.internal.ads.zzahk
    };
    private final zzfj zzc;
    private final zzacy zzd;
    private final zzacu zze;
    private final zzacw zzf;
    private final zzadk zzg;
    private zzach zzh;
    private zzadk zzi;
    private zzadk zzj;
    private int zzk;
    private zzcb zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzp;
    private zzahn zzq;
    private boolean zzr;

    public zzahl() {
        this(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f1  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"extractorOutput", "realTrackOutput"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int zzf(com.google.android.gms.internal.ads.zzacf r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahl.zzf(com.google.android.gms.internal.ads.zzacf):int");
    }

    private final long zzg(long j2) {
        return this.zzm + ((j2 * 1000000) / this.zzd.zzd);
    }

    private final zzahn zzh(zzacf zzacfVar, boolean z) throws IOException {
        ((zzabu) zzacfVar).zzm(this.zzc.zzI(), 0, 4, false);
        this.zzc.zzG(0);
        this.zzd.zza(this.zzc.zzf());
        return new zzahg(zzacfVar.zzd(), zzacfVar.zzf(), this.zzd, false);
    }

    private static boolean zzi(int i2, long j2) {
        return ((long) (i2 & (-128000))) == (j2 & (-128000));
    }

    private final boolean zzj(zzacf zzacfVar) throws IOException {
        zzahn zzahnVar = this.zzq;
        if (zzahnVar != null) {
            long zzc = zzahnVar.zzc();
            if (zzc != -1 && zzacfVar.zze() > zzc - 4) {
                return true;
            }
        }
        try {
            return !zzacfVar.zzm(this.zzc.zzI(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final boolean zzk(zzacf zzacfVar, boolean z) throws IOException {
        int i2;
        int i3;
        int zzb2;
        zzacfVar.zzj();
        if (zzacfVar.zzf() == 0) {
            zzcb zza2 = this.zzf.zza(zzacfVar, null);
            this.zzl = zza2;
            if (zza2 != null) {
                this.zze.zzb(zza2);
            }
            i3 = (int) zzacfVar.zze();
            if (!z) {
                ((zzabu) zzacfVar).zzo(i3, false);
            }
            i2 = 0;
        } else {
            i2 = 0;
            i3 = 0;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (!zzj(zzacfVar)) {
                this.zzc.zzG(0);
                int zzf = this.zzc.zzf();
                if ((i2 == 0 || zzi(zzf, i2)) && (zzb2 = zzacz.zzb(zzf)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.zzd.zza(zzf);
                        i2 = zzf;
                    }
                    ((zzabu) zzacfVar).zzl(zzb2 - 4, false);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == (true != z ? 131072 : 32768)) {
                        if (z) {
                            return false;
                        }
                        throw zzcf.zza("Searched too many bytes.", null);
                    }
                    if (z) {
                        zzacfVar.zzj();
                        ((zzabu) zzacfVar).zzl(i3 + i6, false);
                    } else {
                        ((zzabu) zzacfVar).zzo(1, false);
                    }
                    i5 = i6;
                    i2 = 0;
                    i4 = 0;
                }
            } else if (i4 <= 0) {
                throw new EOFException();
            }
        }
        if (z) {
            ((zzabu) zzacfVar).zzo(i3 + i5, false);
        } else {
            zzacfVar.zzj();
        }
        this.zzk = i2;
        return true;
    }

    public final void zza() {
        this.zzr = true;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final int zzb(zzacf zzacfVar, zzadb zzadbVar) throws IOException {
        zzef.zzb(this.zzi);
        int i2 = zzfs.zza;
        int zzf = zzf(zzacfVar);
        if (zzf == -1 && (this.zzq instanceof zzahh)) {
            if (this.zzq.zza() != zzg(this.zzn)) {
                throw null;
            }
        }
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzc(zzach zzachVar) {
        this.zzh = zzachVar;
        zzadk zzw = zzachVar.zzw(0, 1);
        this.zzi = zzw;
        this.zzj = zzw;
        this.zzh.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzd(long j2, long j3) {
        this.zzk = 0;
        this.zzm = C7963C.TIME_UNSET;
        this.zzn = 0L;
        this.zzp = 0;
        zzahn zzahnVar = this.zzq;
        if (zzahnVar instanceof zzahh) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final boolean zze(zzacf zzacfVar) throws IOException {
        return zzk(zzacfVar, true);
    }

    public zzahl(int i2) {
        this.zzc = new zzfj(10);
        this.zzd = new zzacy();
        this.zze = new zzacu();
        this.zzm = C7963C.TIME_UNSET;
        this.zzf = new zzacw();
        zzacd zzacdVar = new zzacd();
        this.zzg = zzacdVar;
        this.zzj = zzacdVar;
    }
}
