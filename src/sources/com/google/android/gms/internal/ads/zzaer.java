package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzaer extends zzaeq {
    private final zzfj zzb;
    private final zzfj zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzaer(zzadk zzadkVar) {
        super(zzadkVar);
        this.zzb = new zzfj(zzgg.zza);
        this.zzc = new zzfj(4);
    }

    @Override // com.google.android.gms.internal.ads.zzaeq
    protected final boolean zza(zzfj zzfjVar) throws zzaep {
        int zzl = zzfjVar.zzl();
        int i2 = zzl >> 4;
        int i3 = zzl & 15;
        if (i3 == 7) {
            this.zzg = i2;
            return i2 != 5;
        }
        throw new zzaep("Video format not supported: " + i3);
    }

    @Override // com.google.android.gms.internal.ads.zzaeq
    protected final boolean zzb(zzfj zzfjVar, long j2) throws zzcf {
        int i2;
        int zzl = zzfjVar.zzl();
        long zzg = zzfjVar.zzg();
        if (zzl == 0) {
            if (!this.zze) {
                zzfj zzfjVar2 = new zzfj(new byte[zzfjVar.zza()]);
                zzfjVar.zzC(zzfjVar2.zzI(), 0, zzfjVar.zza());
                zzabj zza = zzabj.zza(zzfjVar2);
                this.zzd = zza.zzb;
                zzak zzakVar = new zzak();
                zzakVar.zzU(MimeTypes.VIDEO_H264);
                zzakVar.zzz(zza.zzk);
                zzakVar.zzab(zza.zzc);
                zzakVar.zzH(zza.zzd);
                zzakVar.zzR(zza.zzj);
                zzakVar.zzK(zza.zza);
                this.zza.zzl(zzakVar.zzac());
                this.zze = true;
                return false;
            }
        } else if (zzl == 1 && this.zze) {
            int i3 = this.zzg == 1 ? 1 : 0;
            if (this.zzf) {
                i2 = i3;
            } else if (i3 != 0) {
                i2 = 1;
            }
            byte[] zzI = this.zzc.zzI();
            zzI[0] = 0;
            zzI[1] = 0;
            zzI[2] = 0;
            int i4 = 4 - this.zzd;
            int i5 = 0;
            while (zzfjVar.zza() > 0) {
                zzfjVar.zzC(this.zzc.zzI(), i4, this.zzd);
                this.zzc.zzG(0);
                zzfj zzfjVar3 = this.zzc;
                zzfj zzfjVar4 = this.zzb;
                int zzo = zzfjVar3.zzo();
                zzfjVar4.zzG(0);
                this.zza.zzr(this.zzb, 4);
                this.zza.zzr(zzfjVar, zzo);
                i5 = i5 + 4 + zzo;
            }
            this.zza.zzt(j2 + (zzg * 1000), i2, i5, 0, null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}
