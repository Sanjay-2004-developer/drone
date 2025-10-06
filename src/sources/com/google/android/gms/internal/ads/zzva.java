package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzva extends zztt {
    private static final zzbs zza;
    private final zzum[] zzb;
    private final zzda[] zzc;
    private final ArrayList zzd;
    private final Map zze;
    private final zzfxq zzf;
    private int zzg;
    private long[][] zzh;
    private zzuz zzi;
    private final zztv zzj;

    static {
        zzau zzauVar = new zzau();
        zzauVar.zza("MergingMediaSource");
        zza = zzauVar.zzc();
    }

    public zzva(boolean z, boolean z2, zzum... zzumVarArr) {
        zztv zztvVar = new zztv();
        this.zzb = zzumVarArr;
        this.zzj = zztvVar;
        this.zzd = new ArrayList(Arrays.asList(zzumVarArr));
        this.zzg = -1;
        this.zzc = new zzda[zzumVarArr.length];
        this.zzh = new long[0][];
        this.zze = new HashMap();
        this.zzf = zzfxy.zzb(8).zzb(2).zza();
    }

    @Override // com.google.android.gms.internal.ads.zztt
    protected final /* bridge */ /* synthetic */ void zzA(Object obj, zzum zzumVar, zzda zzdaVar) {
        int i2;
        if (this.zzi != null) {
            return;
        }
        if (this.zzg == -1) {
            i2 = zzdaVar.zzb();
            this.zzg = i2;
        } else {
            int zzb = zzdaVar.zzb();
            int i3 = this.zzg;
            if (zzb != i3) {
                this.zzi = new zzuz(0);
                return;
            }
            i2 = i3;
        }
        if (this.zzh.length == 0) {
            this.zzh = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i2, this.zzc.length);
        }
        this.zzd.remove(zzumVar);
        this.zzc[((Integer) obj).intValue()] = zzdaVar;
        if (this.zzd.isEmpty()) {
            zzo(this.zzc[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzum
    public final void zzG(zzui zzuiVar) {
        zzuy zzuyVar = (zzuy) zzuiVar;
        int i2 = 0;
        while (true) {
            zzum[] zzumVarArr = this.zzb;
            if (i2 >= zzumVarArr.length) {
                return;
            }
            zzumVarArr[i2].zzG(zzuyVar.zzn(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzum
    public final zzui zzI(zzuk zzukVar, zzyn zzynVar, long j2) {
        zzda[] zzdaVarArr = this.zzc;
        int length = this.zzb.length;
        zzui[] zzuiVarArr = new zzui[length];
        int zza2 = zzdaVarArr[0].zza(zzukVar.zza);
        for (int i2 = 0; i2 < length; i2++) {
            zzuiVarArr[i2] = this.zzb[i2].zzI(zzukVar.zza(this.zzc[i2].zzf(zza2)), zzynVar, j2 - this.zzh[zza2][i2]);
        }
        return new zzuy(this.zzj, this.zzh[zza2], zzuiVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzum
    public final zzbs zzJ() {
        zzum[] zzumVarArr = this.zzb;
        return zzumVarArr.length > 0 ? zzumVarArr[0].zzJ() : zza;
    }

    @Override // com.google.android.gms.internal.ads.zztt, com.google.android.gms.internal.ads.zztl
    protected final void zzn(zzhs zzhsVar) {
        super.zzn(zzhsVar);
        int i2 = 0;
        while (true) {
            zzum[] zzumVarArr = this.zzb;
            if (i2 >= zzumVarArr.length) {
                return;
            }
            zzB(Integer.valueOf(i2), zzumVarArr[i2]);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zztt, com.google.android.gms.internal.ads.zztl
    protected final void zzq() {
        super.zzq();
        Arrays.fill(this.zzc, (Object) null);
        this.zzg = -1;
        this.zzi = null;
        this.zzd.clear();
        Collections.addAll(this.zzd, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zztl, com.google.android.gms.internal.ads.zzum
    public final void zzt(zzbs zzbsVar) {
        this.zzb[0].zzt(zzbsVar);
    }

    @Override // com.google.android.gms.internal.ads.zztt
    protected final /* bridge */ /* synthetic */ zzuk zzy(Object obj, zzuk zzukVar) {
        if (((Integer) obj).intValue() == 0) {
            return zzukVar;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zztt, com.google.android.gms.internal.ads.zzum
    public final void zzz() throws IOException {
        zzuz zzuzVar = this.zzi;
        if (zzuzVar != null) {
            throw zzuzVar;
        }
        super.zzz();
    }
}
