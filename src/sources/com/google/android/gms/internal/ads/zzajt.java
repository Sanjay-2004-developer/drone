package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzajt implements zzace {
    public static final zzacl zza = new zzacl() { // from class: com.google.android.gms.internal.ads.zzajs
        @Override // com.google.android.gms.internal.ads.zzacl
        public final /* synthetic */ zzace[] zza(Uri uri, Map map) {
            int i2 = zzack.zza;
            zzacl zzaclVar = zzajt.zza;
            return new zzace[]{new zzajt(0)};
        }
    };
    private final zzaju zzb;
    private final zzfj zzc;
    private final zzfj zzd;
    private final zzfi zze;
    private zzach zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;

    public zzajt() {
        this(0);
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final int zzb(zzacf zzacfVar, zzadb zzadbVar) throws IOException {
        zzef.zzb(this.zzf);
        int zza2 = zzacfVar.zza(this.zzc.zzI(), 0, 2048);
        if (!this.zzj) {
            this.zzf.zzO(new zzadd(C7963C.TIME_UNSET, 0L));
            this.zzj = true;
        }
        if (zza2 == -1) {
            return -1;
        }
        this.zzc.zzG(0);
        this.zzc.zzF(zza2);
        if (!this.zzi) {
            this.zzb.zzd(this.zzg, 4);
            this.zzi = true;
        }
        this.zzb.zza(this.zzc);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzc(zzach zzachVar) {
        this.zzf = zzachVar;
        this.zzb.zzb(zzachVar, new zzalk(Integer.MIN_VALUE, 0, 1));
        zzachVar.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzd(long j2, long j3) {
        this.zzi = false;
        this.zzb.zze();
        this.zzg = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final boolean zze(zzacf zzacfVar) throws IOException {
        zzabu zzabuVar;
        int i2 = 0;
        while (true) {
            zzabuVar = (zzabu) zzacfVar;
            zzabuVar.zzm(this.zzd.zzI(), 0, 10, false);
            this.zzd.zzG(0);
            if (this.zzd.zzn() != 4801587) {
                break;
            }
            this.zzd.zzH(3);
            int zzk = this.zzd.zzk();
            i2 += zzk + 10;
            zzabuVar.zzl(zzk, false);
        }
        zzacfVar.zzj();
        zzabuVar.zzl(i2, false);
        if (this.zzh == -1) {
            this.zzh = i2;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = 0;
        do {
            zzabuVar.zzm(this.zzd.zzI(), 0, 2, false);
            this.zzd.zzG(0);
            if (zzaju.zzf(this.zzd.zzp())) {
                i4++;
                if (i4 >= 4 && i5 > 188) {
                    return true;
                }
                zzabuVar.zzm(this.zzd.zzI(), 0, 4, false);
                this.zze.zzj(14);
                int zzd = this.zze.zzd(13);
                if (zzd <= 6) {
                    i3++;
                    zzacfVar.zzj();
                    zzabuVar.zzl(i3, false);
                } else {
                    zzabuVar.zzl(zzd - 6, false);
                    i5 += zzd;
                }
            } else {
                i3++;
                zzacfVar.zzj();
                zzabuVar.zzl(i3, false);
            }
            i4 = 0;
            i5 = 0;
        } while (i3 - i2 < 8192);
        return false;
    }

    public zzajt(int i2) {
        this.zzb = new zzaju(true, null);
        this.zzc = new zzfj(2048);
        this.zzh = -1L;
        zzfj zzfjVar = new zzfj(10);
        this.zzd = zzfjVar;
        byte[] zzI = zzfjVar.zzI();
        this.zze = new zzfi(zzI, zzI.length);
    }
}
