package com.google.android.gms.internal.ads;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzxe extends zzxs implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final String zzg;
    private final zzxk zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;

    /* JADX WARN: Multi-variable type inference failed */
    public zzxe(int i2, zzdc zzdcVar, int i3, zzxk zzxkVar, int i4, boolean z, zzftz zzftzVar, int i5) {
        super(i2, zzdcVar, i3);
        int i6;
        int i7;
        int i8;
        boolean z2;
        this.zzh = zzxkVar;
        int i9 = 1;
        int i10 = true != zzxkVar.zzQ ? 16 : 24;
        boolean z3 = zzxkVar.zzM;
        this.zzg = zzxw.zzg(this.zzd.zzd);
        this.zzi = zzxw.zzn(i4, false);
        int i11 = 0;
        while (true) {
            i6 = Integer.MAX_VALUE;
            if (i11 >= zzxkVar.zzq.size()) {
                i11 = Integer.MAX_VALUE;
                i7 = 0;
                break;
            } else {
                i7 = zzxw.zza(this.zzd, (String) zzxkVar.zzq.get(i11), false);
                if (i7 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.zzk = i11;
        this.zzj = i7;
        int i12 = this.zzd.zzf;
        int i13 = zzxkVar.zzr;
        this.zzl = Integer.bitCount(0);
        zzam zzamVar = this.zzd;
        int i14 = zzamVar.zzf;
        this.zzm = true;
        this.zzp = 1 == (zzamVar.zze & 1);
        this.zzq = zzamVar.zzz;
        this.zzr = zzamVar.zzA;
        this.zzs = zzamVar.zzi;
        if (zzamVar.zzi != -1) {
            int i15 = zzxkVar.zzt;
        }
        if (zzamVar.zzz != -1) {
            int i16 = zzxkVar.zzs;
        }
        this.zzf = zzftzVar.zza(zzamVar);
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] split = zzfs.zza >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{zzfs.zzA(configuration.locale)};
        for (int i17 = 0; i17 < split.length; i17++) {
            split[i17] = zzfs.zzC(split[i17]);
        }
        int i18 = 0;
        while (true) {
            if (i18 >= split.length) {
                i18 = Integer.MAX_VALUE;
                i8 = 0;
                break;
            } else {
                i8 = zzxw.zza(this.zzd, split[i18], false);
                if (i8 > 0) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        this.zzn = i18;
        this.zzo = i8;
        int i19 = 0;
        while (true) {
            if (i19 >= zzxkVar.zzu.size()) {
                break;
            }
            String str = this.zzd.zzm;
            if (str != null && str.equals(zzxkVar.zzu.get(i19))) {
                i6 = i19;
                break;
            }
            i19++;
        }
        this.zzt = i6;
        this.zzu = (i4 & 384) == 128;
        this.zzv = (i4 & 64) == 64;
        zzxk zzxkVar2 = this.zzh;
        if (zzxw.zzn(i4, zzxkVar2.zzS) && ((z2 = this.zzf) || zzxkVar2.zzL)) {
            zzdh zzdhVar = zzxkVar2.zzv;
            if (zzxw.zzn(i4, false) && z2 && this.zzd.zzi != -1) {
                boolean z4 = zzxkVar2.zzB;
                boolean z5 = zzxkVar2.zzA;
                if ((zzxkVar2.zzU || !z) && (i10 & i4) != 0) {
                    i9 = 2;
                }
            }
        } else {
            i9 = 0;
        }
        this.zze = i9;
    }

    @Override // com.google.android.gms.internal.ads.zzxs
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzxs
    public final /* bridge */ /* synthetic */ boolean zzc(zzxs zzxsVar) {
        String str;
        zzxe zzxeVar = (zzxe) zzxsVar;
        boolean z = this.zzh.zzO;
        zzam zzamVar = this.zzd;
        int i2 = zzamVar.zzz;
        if (i2 == -1) {
            return false;
        }
        zzam zzamVar2 = zzxeVar.zzd;
        if (i2 != zzamVar2.zzz || (str = zzamVar.zzm) == null || !TextUtils.equals(str, zzamVar2.zzm)) {
            return false;
        }
        zzxk zzxkVar = this.zzh;
        boolean z2 = zzxkVar.zzN;
        int i3 = this.zzd.zzA;
        if (i3 == -1 || i3 != zzxeVar.zzd.zzA) {
            return false;
        }
        boolean z3 = zzxkVar.zzP;
        return this.zzu == zzxeVar.zzu && this.zzv == zzxeVar.zzv;
    }

    @Override // java.lang.Comparable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzxe zzxeVar) {
        zzfyd zzfydVar;
        zzfyd zza;
        zzfyd zzfydVar2;
        if (this.zzf && this.zzi) {
            zza = zzxw.zzc;
        } else {
            zzfydVar = zzxw.zzc;
            zza = zzfydVar.zza();
        }
        zzfwj zzd = zzfwj.zzj().zzd(this.zzi, zzxeVar.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzxeVar.zzk), zzfyd.zzc().zza()).zzb(this.zzj, zzxeVar.zzj).zzb(this.zzl, zzxeVar.zzl).zzd(this.zzp, zzxeVar.zzp);
        boolean z = zzxeVar.zzm;
        zzfwj zzc = zzd.zzd(true, true).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzxeVar.zzn), zzfyd.zzc().zza()).zzb(this.zzo, zzxeVar.zzo).zzd(this.zzf, zzxeVar.zzf).zzc(Integer.valueOf(this.zzt), Integer.valueOf(zzxeVar.zzt), zzfyd.zzc().zza());
        Integer valueOf = Integer.valueOf(this.zzs);
        Integer valueOf2 = Integer.valueOf(zzxeVar.zzs);
        boolean z2 = this.zzh.zzA;
        zzfydVar2 = zzxw.zzd;
        zzfwj zzc2 = zzc.zzc(valueOf, valueOf2, zzfydVar2).zzd(this.zzu, zzxeVar.zzu).zzd(this.zzv, zzxeVar.zzv).zzc(Integer.valueOf(this.zzq), Integer.valueOf(zzxeVar.zzq), zza).zzc(Integer.valueOf(this.zzr), Integer.valueOf(zzxeVar.zzr), zza);
        Integer valueOf3 = Integer.valueOf(this.zzs);
        Integer valueOf4 = Integer.valueOf(zzxeVar.zzs);
        if (!zzfs.zzF(this.zzg, zzxeVar.zzg)) {
            zza = zzxw.zzd;
        }
        return zzc2.zzc(valueOf3, valueOf4, zza).zza();
    }
}
