package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzom implements zzmj {
    private final zzeg zza;
    private final zzcx zzb;
    private final zzcz zzc;
    private final zzol zzd;
    private final SparseArray zze;
    private zzew zzf;
    private zzcr zzg;
    private zzeq zzh;
    private boolean zzi;

    public static /* synthetic */ void zzV(zzom zzomVar) {
        final zzmk zzT = zzomVar.zzT();
        zzomVar.zzY(zzT, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new zzet() { // from class: com.google.android.gms.internal.ads.zzmo
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
        zzomVar.zzf.zze();
    }

    private final zzmk zzaa(int i2, zzuk zzukVar) {
        zzcr zzcrVar = this.zzg;
        zzcrVar.getClass();
        if (zzukVar != null) {
            return this.zzd.zza(zzukVar) != null ? zzZ(zzukVar) : zzU(zzda.zza, i2, zzukVar);
        }
        zzda zzn = zzcrVar.zzn();
        if (i2 >= zzn.zzc()) {
            zzn = zzda.zza;
        }
        return zzU(zzn, i2, null);
    }

    private final zzmk zzab() {
        return zzZ(this.zzd.zzd());
    }

    private final zzmk zzac() {
        return zzZ(this.zzd.zze());
    }

    private final zzmk zzad(zzch zzchVar) {
        zzuk zzukVar;
        return (!(zzchVar instanceof zzit) || (zzukVar = ((zzit) zzchVar).zzj) == null) ? zzT() : zzZ(zzukVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzA(final zzam zzamVar, final zzim zzimVar) {
        final zzmk zzac = zzac();
        zzY(zzac, 1009, new zzet() { // from class: com.google.android.gms.internal.ads.zzoa
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zze(zzmk.this, zzamVar, zzimVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzB(final long j2) {
        final zzmk zzac = zzac();
        zzY(zzac, 1010, new zzet(j2) { // from class: com.google.android.gms.internal.ads.zzne
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzC(final Exception exc) {
        final zzmk zzac = zzac();
        zzY(zzac, 1014, new zzet() { // from class: com.google.android.gms.internal.ads.zzoi
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzD(final zzpp zzppVar) {
        final zzmk zzac = zzac();
        zzY(zzac, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new zzet() { // from class: com.google.android.gms.internal.ads.zznx
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzE(final zzpp zzppVar) {
        final zzmk zzac = zzac();
        zzY(zzac, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new zzet() { // from class: com.google.android.gms.internal.ads.zzoh
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzF(final int i2, final long j2, final long j3) {
        final zzmk zzac = zzac();
        zzY(zzac, 1011, new zzet(i2, j2, j3) { // from class: com.google.android.gms.internal.ads.zzna
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzG(final int i2, final long j2) {
        final zzmk zzab = zzab();
        zzY(zzab, 1018, new zzet() { // from class: com.google.android.gms.internal.ads.zznk
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzh(zzmk.this, i2, j2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzH(final Object obj, final long j2) {
        final zzmk zzac = zzac();
        zzY(zzac, 26, new zzet() { // from class: com.google.android.gms.internal.ads.zzoe
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj2) {
                ((zzmm) obj2).zzn(zzmk.this, obj, j2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzI(final Exception exc) {
        final zzmk zzac = zzac();
        zzY(zzac, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new zzet() { // from class: com.google.android.gms.internal.ads.zzmz
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzJ(final String str, final long j2, final long j3) {
        final zzmk zzac = zzac();
        zzY(zzac, 1016, new zzet(str, j3, j2) { // from class: com.google.android.gms.internal.ads.zzog
            public final /* synthetic */ String zzb;

            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzK(final String str) {
        final zzmk zzac = zzac();
        zzY(zzac, 1019, new zzet() { // from class: com.google.android.gms.internal.ads.zznj
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzL(final zzil zzilVar) {
        final zzmk zzab = zzab();
        zzY(zzab, 1020, new zzet() { // from class: com.google.android.gms.internal.ads.zznw
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzo(zzmk.this, zzilVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzM(final zzil zzilVar) {
        final zzmk zzac = zzac();
        zzY(zzac, 1015, new zzet() { // from class: com.google.android.gms.internal.ads.zzoc
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzN(final long j2, final int i2) {
        final zzmk zzab = zzab();
        zzY(zzab, 1021, new zzet(j2, i2) { // from class: com.google.android.gms.internal.ads.zzno
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzO(final zzam zzamVar, final zzim zzimVar) {
        final zzmk zzac = zzac();
        zzY(zzac, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, new zzet() { // from class: com.google.android.gms.internal.ads.zznv
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzp(zzmk.this, zzamVar, zzimVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzP() {
        zzeq zzeqVar = this.zzh;
        zzef.zzb(zzeqVar);
        zzeqVar.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzod
            @Override // java.lang.Runnable
            public final void run() {
                zzom.zzV(zzom.this);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzQ(zzmm zzmmVar) {
        this.zzf.zzf(zzmmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzR(final zzcr zzcrVar, Looper looper) {
        zzfwu zzfwuVar;
        boolean z = true;
        if (this.zzg != null) {
            zzfwuVar = this.zzd.zzb;
            if (!zzfwuVar.isEmpty()) {
                z = false;
            }
        }
        zzef.zzf(z);
        zzcrVar.getClass();
        this.zzg = zzcrVar;
        this.zzh = this.zza.zzb(looper, null);
        this.zzf = this.zzf.zza(looper, new zzeu() { // from class: com.google.android.gms.internal.ads.zznc
            @Override // com.google.android.gms.internal.ads.zzeu
            public final void zza(Object obj, zzah zzahVar) {
                zzom.this.zzW(zzcrVar, (zzmm) obj, zzahVar);
            }
        });
    }

    protected final zzmk zzT() {
        return zzZ(this.zzd.zzb());
    }

    @RequiresNonNull({"player"})
    protected final zzmk zzU(zzda zzdaVar, int i2, zzuk zzukVar) {
        zzuk zzukVar2 = true == zzdaVar.zzo() ? null : zzukVar;
        long zza = this.zza.zza();
        boolean z = zzdaVar.equals(this.zzg.zzn()) && i2 == this.zzg.zzd();
        long j2 = 0;
        if (zzukVar2 == null || !zzukVar2.zzb()) {
            if (z) {
                j2 = this.zzg.zzj();
            } else if (!zzdaVar.zzo()) {
                long j3 = zzdaVar.zze(i2, this.zzc, 0L).zzn;
                j2 = zzfs.zzt(0L);
            }
        } else if (z && this.zzg.zzb() == zzukVar2.zzb && this.zzg.zzc() == zzukVar2.zzc) {
            j2 = this.zzg.zzk();
        }
        return new zzmk(zza, zzdaVar, i2, zzukVar2, j2, this.zzg.zzn(), this.zzg.zzd(), this.zzd.zzb(), this.zzg.zzk(), this.zzg.zzm());
    }

    final /* synthetic */ void zzW(zzcr zzcrVar, zzmm zzmmVar, zzah zzahVar) {
        zzmmVar.zzi(zzcrVar, new zzml(zzahVar, this.zze));
    }

    @Override // com.google.android.gms.internal.ads.zzyl
    public final void zzX(final int i2, final long j2, final long j3) {
        final zzmk zzZ = zzZ(this.zzd.zzc());
        zzY(zzZ, 1006, new zzet() { // from class: com.google.android.gms.internal.ads.zzmx
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzf(zzmk.this, i2, j2, j3);
            }
        });
    }

    protected final void zzY(zzmk zzmkVar, int i2, zzet zzetVar) {
        this.zze.put(i2, zzmkVar);
        zzew zzewVar = this.zzf;
        zzewVar.zzd(i2, zzetVar);
        zzewVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zza(final zzcn zzcnVar) {
        final zzmk zzT = zzT();
        zzY(zzT, 13, new zzet() { // from class: com.google.android.gms.internal.ads.zzmt
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void zzae(int i2, zzuk zzukVar, final zzug zzugVar) {
        final zzmk zzaa = zzaa(i2, zzukVar);
        zzY(zzaa, 1004, new zzet() { // from class: com.google.android.gms.internal.ads.zznp
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzg(zzmk.this, zzugVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void zzaf(int i2, zzuk zzukVar, final zzub zzubVar, final zzug zzugVar) {
        final zzmk zzaa = zzaa(i2, zzukVar);
        zzY(zzaa, 1002, new zzet() { // from class: com.google.android.gms.internal.ads.zznq
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void zzag(int i2, zzuk zzukVar, final zzub zzubVar, final zzug zzugVar) {
        final zzmk zzaa = zzaa(i2, zzukVar);
        zzY(zzaa, 1001, new zzet() { // from class: com.google.android.gms.internal.ads.zznu
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void zzah(int i2, zzuk zzukVar, final zzub zzubVar, final zzug zzugVar, final IOException iOException, final boolean z) {
        final zzmk zzaa = zzaa(i2, zzukVar);
        zzY(zzaa, 1003, new zzet() { // from class: com.google.android.gms.internal.ads.zznb
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzj(zzmk.this, zzubVar, zzugVar, iOException, z);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzuu
    public final void zzai(int i2, zzuk zzukVar, final zzub zzubVar, final zzug zzugVar) {
        final zzmk zzaa = zzaa(i2, zzukVar);
        zzY(zzaa, 1000, new zzet() { // from class: com.google.android.gms.internal.ads.zzms
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzb(final boolean z) {
        final zzmk zzT = zzT();
        zzY(zzT, 3, new zzet(z) { // from class: com.google.android.gms.internal.ads.zzmq
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzc(final boolean z) {
        final zzmk zzT = zzT();
        zzY(zzT, 7, new zzet(z) { // from class: com.google.android.gms.internal.ads.zznf
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzd(final zzbs zzbsVar, final int i2) {
        final zzmk zzT = zzT();
        zzY(zzT, 1, new zzet(zzbsVar, i2) { // from class: com.google.android.gms.internal.ads.zzmv
            public final /* synthetic */ zzbs zzb;

            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zze(final zzby zzbyVar) {
        final zzmk zzT = zzT();
        zzY(zzT, 14, new zzet() { // from class: com.google.android.gms.internal.ads.zzoj
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzf(final boolean z, final int i2) {
        final zzmk zzT = zzT();
        zzY(zzT, 5, new zzet(z, i2) { // from class: com.google.android.gms.internal.ads.zznm
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzg(final zzcj zzcjVar) {
        final zzmk zzT = zzT();
        zzY(zzT, 12, new zzet() { // from class: com.google.android.gms.internal.ads.zzmn
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzh(final int i2) {
        final zzmk zzT = zzT();
        zzY(zzT, 4, new zzet() { // from class: com.google.android.gms.internal.ads.zznt
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzk(zzmk.this, i2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzi(final int i2) {
        final zzmk zzT = zzT();
        zzY(zzT, 6, new zzet(i2) { // from class: com.google.android.gms.internal.ads.zzni
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzj(final zzch zzchVar) {
        final zzmk zzad = zzad(zzchVar);
        zzY(zzad, 10, new zzet() { // from class: com.google.android.gms.internal.ads.zznr
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzl(zzmk.this, zzchVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzk(final zzch zzchVar) {
        final zzmk zzad = zzad(zzchVar);
        zzY(zzad, 10, new zzet() { // from class: com.google.android.gms.internal.ads.zznl
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzl(final boolean z, final int i2) {
        final zzmk zzT = zzT();
        zzY(zzT, -1, new zzet(z, i2) { // from class: com.google.android.gms.internal.ads.zznd
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzn(final boolean z) {
        final zzmk zzac = zzac();
        zzY(zzac, 23, new zzet(z) { // from class: com.google.android.gms.internal.ads.zzmw
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzo(final int i2, final int i3) {
        final zzmk zzac = zzac();
        zzY(zzac, 24, new zzet(i2, i3) { // from class: com.google.android.gms.internal.ads.zzok
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzq(final zzdn zzdnVar) {
        final zzmk zzT = zzT();
        zzY(zzT, 2, new zzet() { // from class: com.google.android.gms.internal.ads.zzng
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzr(final zzdu zzduVar) {
        final zzmk zzac = zzac();
        zzY(zzac, 25, new zzet() { // from class: com.google.android.gms.internal.ads.zzny
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                zzmk zzmkVar = zzmk.this;
                zzdu zzduVar2 = zzduVar;
                ((zzmm) obj).zzq(zzmkVar, zzduVar2);
                int i2 = zzduVar2.zzc;
                int i3 = zzduVar2.zzd;
                int i4 = zzduVar2.zze;
                float f2 = zzduVar2.zzf;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzs(final float f2) {
        final zzmk zzac = zzac();
        zzY(zzac, 22, new zzet(f2) { // from class: com.google.android.gms.internal.ads.zzmy
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzt(zzmm zzmmVar) {
        this.zzf.zzb(zzmmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzu() {
        if (this.zzi) {
            return;
        }
        final zzmk zzT = zzT();
        this.zzi = true;
        zzY(zzT, -1, new zzet() { // from class: com.google.android.gms.internal.ads.zznz
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzv(final Exception exc) {
        final zzmk zzac = zzac();
        zzY(zzac, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new zzet() { // from class: com.google.android.gms.internal.ads.zzof
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzw(final String str, final long j2, final long j3) {
        final zzmk zzac = zzac();
        zzY(zzac, 1008, new zzet(str, j3, j2) { // from class: com.google.android.gms.internal.ads.zznh
            public final /* synthetic */ String zzb;

            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzx(final String str) {
        final zzmk zzac = zzac();
        zzY(zzac, PointerIconCompat.TYPE_NO_DROP, new zzet() { // from class: com.google.android.gms.internal.ads.zzmr
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzy(final zzil zzilVar) {
        final zzmk zzab = zzab();
        zzY(zzab, 1013, new zzet() { // from class: com.google.android.gms.internal.ads.zzns
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzz(final zzil zzilVar) {
        final zzmk zzac = zzac();
        zzY(zzac, 1007, new zzet() { // from class: com.google.android.gms.internal.ads.zzmp
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    private final zzmk zzZ(zzuk zzukVar) {
        this.zzg.getClass();
        zzda zza = zzukVar == null ? null : this.zzd.zza(zzukVar);
        if (zzukVar != null && zza != null) {
            return zzU(zza, zza.zzn(zzukVar.zza, this.zzb).zzd, zzukVar);
        }
        int zzd = this.zzg.zzd();
        zzda zzn = this.zzg.zzn();
        if (zzd >= zzn.zzc()) {
            zzn = zzda.zza;
        }
        return zzU(zzn, zzd, null);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzS(List list, zzuk zzukVar) {
        zzcr zzcrVar = this.zzg;
        zzcrVar.getClass();
        this.zzd.zzh(list, zzukVar, zzcrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzm(final zzcq zzcqVar, final zzcq zzcqVar2, final int i2) {
        if (i2 == 1) {
            this.zzi = false;
            i2 = 1;
        }
        zzol zzolVar = this.zzd;
        zzcr zzcrVar = this.zzg;
        zzcrVar.getClass();
        zzolVar.zzg(zzcrVar);
        final zzmk zzT = zzT();
        zzY(zzT, 11, new zzet() { // from class: com.google.android.gms.internal.ads.zzob
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
                ((zzmm) obj).zzm(zzmk.this, zzcqVar, zzcqVar2, i2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzp(zzda zzdaVar, final int i2) {
        zzcr zzcrVar = this.zzg;
        zzcrVar.getClass();
        this.zzd.zzi(zzcrVar);
        final zzmk zzT = zzT();
        zzY(zzT, 0, new zzet(i2) { // from class: com.google.android.gms.internal.ads.zzmu
            @Override // com.google.android.gms.internal.ads.zzet
            public final void zza(Object obj) {
            }
        });
    }

    public zzom(zzeg zzegVar) {
        zzegVar.getClass();
        this.zza = zzegVar;
        this.zzf = new zzew(zzfs.zzx(), zzegVar, new zzeu() { // from class: com.google.android.gms.internal.ads.zznn
            @Override // com.google.android.gms.internal.ads.zzeu
            public final void zza(Object obj, zzah zzahVar) {
            }
        });
        zzcx zzcxVar = new zzcx();
        this.zzb = zzcxVar;
        this.zzc = new zzcz();
        this.zzd = new zzol(zzcxVar);
        this.zze = new SparseArray();
    }
}
