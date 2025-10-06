package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public abstract class zzik implements zzlz, zzmb {
    private final int zzb;
    private zzmc zzd;
    private int zze;
    private zzov zzf;
    private zzeg zzg;
    private int zzh;
    private zzwa zzi;
    private zzam[] zzj;
    private long zzk;
    private long zzl;
    private boolean zzn;
    private boolean zzo;
    private zzma zzq;
    private final Object zza = new Object();
    private final zzkv zzc = new zzkv();
    private long zzm = Long.MIN_VALUE;
    private zzda zzp = zzda.zza;

    public zzik(int i2) {
        this.zzb = i2;
    }

    private final void zzX(long j2, boolean z) throws zzit {
        this.zzn = false;
        this.zzl = j2;
        this.zzm = j2;
        zzy(j2, z);
    }

    protected void zzA() {
    }

    protected void zzB() throws zzit {
    }

    protected void zzC() {
    }

    protected void zzD(zzam[] zzamVarArr, long j2, long j3, zzuk zzukVar) throws zzit {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzE() {
        zzef.zzf(this.zzh == 0);
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzF(zzam[] zzamVarArr, zzwa zzwaVar, long j2, long j3, zzuk zzukVar) throws zzit {
        zzef.zzf(!this.zzn);
        this.zzi = zzwaVar;
        if (this.zzm == Long.MIN_VALUE) {
            this.zzm = j2;
        }
        this.zzj = zzamVarArr;
        this.zzk = j3;
        zzD(zzamVarArr, j2, j3, zzukVar);
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzG() {
        zzef.zzf(this.zzh == 0);
        zzkv zzkvVar = this.zzc;
        zzkvVar.zzb = null;
        zzkvVar.zza = null;
        zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzH(long j2) throws zzit {
        zzX(j2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzI() {
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    public final void zzJ(zzma zzmaVar) {
        synchronized (this.zza) {
            this.zzq = zzmaVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public /* synthetic */ void zzK(float f2, float f3) {
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzL(zzda zzdaVar) {
        if (zzfs.zzF(this.zzp, zzdaVar)) {
            return;
        }
        this.zzp = zzdaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzM() throws zzit {
        zzef.zzf(this.zzh == 1);
        this.zzh = 2;
        zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzN() {
        zzef.zzf(this.zzh == 2);
        this.zzh = 1;
        zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final boolean zzO() {
        return this.zzm == Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final boolean zzP() {
        return this.zzn;
    }

    protected final zzam[] zzR() {
        zzam[] zzamVarArr = this.zzj;
        zzamVarArr.getClass();
        return zzamVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzlz, com.google.android.gms.internal.ads.zzmb
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final int zzbd() {
        return this.zzh;
    }

    protected final int zzbe(zzkv zzkvVar, zzib zzibVar, int i2) {
        zzwa zzwaVar = this.zzi;
        zzwaVar.getClass();
        int zza = zzwaVar.zza(zzkvVar, zzibVar, i2);
        if (zza == -4) {
            if (zzibVar.zzf()) {
                this.zzm = Long.MIN_VALUE;
                return this.zzn ? -4 : -3;
            }
            long j2 = zzibVar.zze + this.zzk;
            zzibVar.zze = j2;
            this.zzm = Math.max(this.zzm, j2);
        } else if (zza == -5) {
            zzam zzamVar = zzkvVar.zza;
            zzamVar.getClass();
            long j3 = zzamVar.zzq;
            if (j3 != Long.MAX_VALUE) {
                zzak zzb = zzamVar.zzb();
                zzb.zzY(j3 + this.zzk);
                zzkvVar.zza = zzb.zzac();
                return -5;
            }
        }
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final long zzbf() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    public int zze() throws zzit {
        return 0;
    }

    protected final long zzf() {
        return this.zzl;
    }

    protected final zzeg zzh() {
        zzeg zzegVar = this.zzg;
        zzegVar.getClass();
        return zzegVar;
    }

    protected final zzit zzi(Throwable th, zzam zzamVar, boolean z, int i2) {
        int i3;
        if (zzamVar != null && !this.zzo) {
            this.zzo = true;
            try {
                int zzW = zzW(zzamVar) & 7;
                this.zzo = false;
                i3 = zzW;
            } catch (zzit unused) {
                this.zzo = false;
            } catch (Throwable th2) {
                this.zzo = false;
                throw th2;
            }
            return zzit.zzb(th, zzS(), this.zze, zzamVar, i3, z, i2);
        }
        i3 = 4;
        return zzit.zzb(th, zzS(), this.zze, zzamVar, i3, z, i2);
    }

    protected final zzkv zzj() {
        zzkv zzkvVar = this.zzc;
        zzkvVar.zzb = null;
        zzkvVar.zza = null;
        return zzkvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public zzlb zzk() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final zzmb zzl() {
        return this;
    }

    protected final zzmc zzm() {
        zzmc zzmcVar = this.zzd;
        zzmcVar.getClass();
        return zzmcVar;
    }

    protected final zzov zzn() {
        zzov zzovVar = this.zzf;
        zzovVar.getClass();
        return zzovVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final zzwa zzo() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    public final void zzp() {
        synchronized (this.zza) {
            this.zzq = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzq() {
        zzef.zzf(this.zzh == 1);
        zzkv zzkvVar = this.zzc;
        zzkvVar.zzb = null;
        zzkvVar.zza = null;
        this.zzh = 0;
        this.zzi = null;
        this.zzj = null;
        this.zzn = false;
        zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzr(zzmc zzmcVar, zzam[] zzamVarArr, zzwa zzwaVar, long j2, boolean z, boolean z2, long j3, long j4, zzuk zzukVar) throws zzit {
        zzef.zzf(this.zzh == 0);
        this.zzd = zzmcVar;
        this.zzh = 1;
        zzx(z, z2);
        zzF(zzamVarArr, zzwaVar, j3, j4, zzukVar);
        zzX(j3, z);
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public /* synthetic */ void zzs() {
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public void zzt(int i2, Object obj) throws zzit {
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzu(int i2, zzov zzovVar, zzeg zzegVar) {
        this.zze = i2;
        this.zzf = zzovVar;
        this.zzg = zzegVar;
    }

    protected void zzw() {
        throw null;
    }

    protected void zzx(boolean z, boolean z2) throws zzit {
    }

    protected void zzy(long j2, boolean z) throws zzit {
        throw null;
    }

    protected void zzz() {
    }

    protected final boolean zzQ() {
        if (zzO()) {
            return this.zzn;
        }
        zzwa zzwaVar = this.zzi;
        zzwaVar.getClass();
        return zzwaVar.zze();
    }

    protected final int zzd(long j2) {
        zzwa zzwaVar = this.zzi;
        zzwaVar.getClass();
        return zzwaVar.zzb(j2 - this.zzk);
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzv() throws IOException {
        zzwa zzwaVar = this.zzi;
        zzwaVar.getClass();
        zzwaVar.zzd();
    }
}
