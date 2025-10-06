package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzakm implements zzajy {
    private final zzfj zza;
    private final zzacy zzb;
    private final String zzc;
    private zzadk zzd;
    private String zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private long zzl;

    public zzakm() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zza(zzfj zzfjVar) {
        zzef.zzb(this.zzd);
        while (zzfjVar.zza() > 0) {
            int i2 = this.zzf;
            if (i2 == 0) {
                byte[] zzI = zzfjVar.zzI();
                int zzc = zzfjVar.zzc();
                int zzd = zzfjVar.zzd();
                while (true) {
                    if (zzc >= zzd) {
                        zzfjVar.zzG(zzd);
                        break;
                    }
                    int i3 = zzc + 1;
                    byte b2 = zzI[zzc];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.zzi && (b2 & 224) == 224;
                    this.zzi = z;
                    if (z2) {
                        zzfjVar.zzG(i3);
                        this.zzi = false;
                        this.zza.zzI()[1] = zzI[zzc];
                        this.zzg = 2;
                        this.zzf = 1;
                        break;
                    }
                    zzc = i3;
                }
            } else if (i2 != 1) {
                int min = Math.min(zzfjVar.zza(), this.zzk - this.zzg);
                this.zzd.zzr(zzfjVar, min);
                int i4 = this.zzg + min;
                this.zzg = i4;
                int i5 = this.zzk;
                if (i4 >= i5) {
                    long j2 = this.zzl;
                    if (j2 != C7963C.TIME_UNSET) {
                        this.zzd.zzt(j2, 1, i5, 0, null);
                        this.zzl += this.zzj;
                    }
                    this.zzg = 0;
                    this.zzf = 0;
                }
            } else {
                int min2 = Math.min(zzfjVar.zza(), 4 - this.zzg);
                zzfjVar.zzC(this.zza.zzI(), this.zzg, min2);
                int i6 = this.zzg + min2;
                this.zzg = i6;
                if (i6 >= 4) {
                    this.zza.zzG(0);
                    if (this.zzb.zza(this.zza.zzf())) {
                        this.zzk = this.zzb.zzc;
                        if (!this.zzh) {
                            this.zzj = (r0.zzg * 1000000) / r0.zzd;
                            zzak zzakVar = new zzak();
                            zzakVar.zzJ(this.zze);
                            zzakVar.zzU(this.zzb.zzb);
                            zzakVar.zzN(4096);
                            zzakVar.zzy(this.zzb.zze);
                            zzakVar.zzV(this.zzb.zzd);
                            zzakVar.zzM(this.zzc);
                            this.zzd.zzl(zzakVar.zzac());
                            this.zzh = true;
                        }
                        this.zza.zzG(0);
                        this.zzd.zzr(this.zza, 4);
                        this.zzf = 2;
                    } else {
                        this.zzg = 0;
                        this.zzf = 1;
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzb(zzach zzachVar, zzalk zzalkVar) {
        zzalkVar.zzc();
        this.zze = zzalkVar.zzb();
        this.zzd = zzachVar.zzw(zzalkVar.zza(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzc(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zzd(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.zzl = j2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajy
    public final void zze() {
        this.zzf = 0;
        this.zzg = 0;
        this.zzi = false;
        this.zzl = C7963C.TIME_UNSET;
    }

    public zzakm(String str) {
        this.zzf = 0;
        zzfj zzfjVar = new zzfj(4);
        this.zza = zzfjVar;
        zzfjVar.zzI()[0] = -1;
        this.zzb = new zzacy();
        this.zzl = C7963C.TIME_UNSET;
        this.zzc = str;
    }
}
