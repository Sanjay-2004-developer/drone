package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzlx extends zzic {
    public static final /* synthetic */ int zzc = 0;
    private final int zzd;
    private final int zze;
    private final int[] zzf;
    private final int[] zzg;
    private final zzda[] zzh;
    private final Object[] zzi;
    private final HashMap zzj;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzlx(java.util.Collection r7, com.google.android.gms.internal.ads.zzwd r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            com.google.android.gms.internal.ads.zzda[] r0 = new com.google.android.gms.internal.ads.zzda[r0]
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = 0
        Lc:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L22
            java.lang.Object r4 = r1.next()
            com.google.android.gms.internal.ads.zzlg r4 = (com.google.android.gms.internal.ads.zzlg) r4
            int r5 = r3 + 1
            com.google.android.gms.internal.ads.zzda r4 = r4.zza()
            r0[r3] = r4
            r3 = r5
            goto Lc
        L22:
            int r1 = r7.size()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r7.next()
            com.google.android.gms.internal.ads.zzlg r3 = (com.google.android.gms.internal.ads.zzlg) r3
            int r4 = r2 + 1
            java.lang.Object r3 = r3.zzb()
            r1[r2] = r3
            r2 = r4
            goto L2c
        L42:
            r6.<init>(r0, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlx.<init>(java.util.Collection, com.google.android.gms.internal.ads.zzwd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzic
    protected final int zzp(Object obj) {
        Integer num = (Integer) this.zzj.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.internal.ads.zzic
    protected final int zzq(int i2) {
        return zzfs.zzb(this.zzf, i2 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzic
    protected final int zzr(int i2) {
        return zzfs.zzb(this.zzg, i2 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzic
    protected final int zzs(int i2) {
        return this.zzf[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzic
    protected final int zzt(int i2) {
        return this.zzg[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzic
    protected final zzda zzu(int i2) {
        return this.zzh[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzic
    protected final Object zzv(int i2) {
        return this.zzi[i2];
    }

    final List zzw() {
        return Arrays.asList(this.zzh);
    }

    public final zzlx zzx(zzwd zzwdVar) {
        zzda[] zzdaVarArr = new zzda[this.zzh.length];
        int i2 = 0;
        while (true) {
            zzda[] zzdaVarArr2 = this.zzh;
            if (i2 >= zzdaVarArr2.length) {
                return new zzlx(zzdaVarArr, this.zzi, zzwdVar);
            }
            zzdaVarArr[i2] = new zzlw(this, zzdaVarArr2[i2]);
            i2++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzlx(zzda[] zzdaVarArr, Object[] objArr, zzwd zzwdVar) {
        super(false, zzwdVar);
        int i2 = 0;
        this.zzh = zzdaVarArr;
        int length = zzdaVarArr.length;
        this.zzf = new int[length];
        this.zzg = new int[length];
        this.zzi = objArr;
        this.zzj = new HashMap();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < zzdaVarArr.length) {
            zzda zzdaVar = zzdaVarArr[i2];
            this.zzh[i5] = zzdaVar;
            this.zzg[i5] = i3;
            this.zzf[i5] = i4;
            i3 += zzdaVar.zzc();
            i4 += this.zzh[i5].zzb();
            this.zzj.put(objArr[i5], Integer.valueOf(i5));
            i2++;
            i5++;
        }
        this.zzd = i3;
        this.zze = i4;
    }
}
