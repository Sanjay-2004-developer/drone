package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzop implements zzot {
    public static final zzfuo zza = new zzfuo() { // from class: com.google.android.gms.internal.ads.zzon
        @Override // com.google.android.gms.internal.ads.zzfuo
        public final Object zza() {
            String zzn;
            zzn = zzop.zzn();
            return zzn;
        }
    };
    private static final Random zzb = new Random();
    private final zzcz zzc;
    private final zzcx zzd;
    private final HashMap zze;
    private final zzfuo zzf;
    private zzos zzg;
    private zzda zzh;
    private String zzi;
    private long zzj;

    public zzop() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzl() {
        zzoo zzooVar = (zzoo) this.zze.get(this.zzi);
        return (zzooVar == null || zzooVar.zzd == -1) ? this.zzj + 1 : zzooVar.zzd;
    }

    private final zzoo zzm(int i2, zzuk zzukVar) {
        long j2 = Long.MAX_VALUE;
        zzoo zzooVar = null;
        for (zzoo zzooVar2 : this.zze.values()) {
            zzooVar2.zzg(i2, zzukVar);
            if (zzooVar2.zzj(i2, zzukVar)) {
                long j3 = zzooVar2.zzd;
                if (j3 == -1 || j3 < j2) {
                    zzooVar = zzooVar2;
                    j2 = j3;
                } else if (j3 == j2) {
                    int i3 = zzfs.zza;
                    if (zzooVar.zze != null && zzooVar2.zze != null) {
                        zzooVar = zzooVar2;
                    }
                }
            }
        }
        if (zzooVar != null) {
            return zzooVar;
        }
        String zzn = zzn();
        zzoo zzooVar3 = new zzoo(this, zzn, i2, zzukVar);
        this.zze.put(zzn, zzooVar3);
        return zzooVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzn() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private final void zzo(zzoo zzooVar) {
        if (zzooVar.zzd != -1) {
            this.zzj = zzooVar.zzd;
        }
        this.zzi = null;
    }

    @RequiresNonNull({ServiceSpecificExtraArgs.CastExtraArgs.LISTENER})
    private final void zzp(zzmk zzmkVar) {
        if (zzmkVar.zzb.zzo()) {
            String str = this.zzi;
            if (str != null) {
                zzoo zzooVar = (zzoo) this.zze.get(str);
                zzooVar.getClass();
                zzo(zzooVar);
                return;
            }
            return;
        }
        zzoo zzooVar2 = (zzoo) this.zze.get(this.zzi);
        zzoo zzm = zzm(zzmkVar.zzc, zzmkVar.zzd);
        this.zzi = zzm.zzb;
        zzi(zzmkVar);
        zzuk zzukVar = zzmkVar.zzd;
        if (zzukVar == null || !zzukVar.zzb()) {
            return;
        }
        if (zzooVar2 != null) {
            if (zzooVar2.zzd == zzukVar.zzd && zzooVar2.zze != null && zzooVar2.zze.zzb == zzmkVar.zzd.zzb && zzooVar2.zze.zzc == zzmkVar.zzd.zzc) {
                return;
            }
        }
        zzuk zzukVar2 = zzmkVar.zzd;
        String unused = zzm(zzmkVar.zzc, new zzuk(zzukVar2.zza, zzukVar2.zzd)).zzb;
        String unused2 = zzm.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzot
    public final synchronized String zze() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzot
    public final synchronized String zzf(zzda zzdaVar, zzuk zzukVar) {
        return zzm(zzdaVar.zzn(zzukVar.zza, this.zzd).zzd, zzukVar).zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzot
    public final synchronized void zzg(zzmk zzmkVar) {
        zzos zzosVar;
        String str = this.zzi;
        if (str != null) {
            zzoo zzooVar = (zzoo) this.zze.get(str);
            zzooVar.getClass();
            zzo(zzooVar);
        }
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzoo zzooVar2 = (zzoo) it.next();
            it.remove();
            if (zzooVar2.zzf && (zzosVar = this.zzg) != null) {
                zzosVar.zzd(zzmkVar, zzooVar2.zzb, false);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzot
    public final void zzh(zzos zzosVar) {
        this.zzg = zzosVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r0.zzc == r10.zzc) goto L18;
     */
    @Override // com.google.android.gms.internal.ads.zzot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zzi(com.google.android.gms.internal.ads.zzmk r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.zzos r0 = r9.zzg     // Catch: java.lang.Throwable -> Lc6
            r0.getClass()
            com.google.android.gms.internal.ads.zzda r0 = r10.zzb     // Catch: java.lang.Throwable -> Lc6
            boolean r0 = r0.zzo()     // Catch: java.lang.Throwable -> Lc6
            if (r0 == 0) goto L10
            goto Lc4
        L10:
            com.google.android.gms.internal.ads.zzuk r0 = r10.zzd     // Catch: java.lang.Throwable -> Lc6
            if (r0 == 0) goto L3c
            long r1 = r9.zzl()     // Catch: java.lang.Throwable -> Lc6
            long r3 = r0.zzd     // Catch: java.lang.Throwable -> Lc6
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lc4
            java.util.HashMap r0 = r9.zze     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r1 = r9.zzi     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzoo r0 = (com.google.android.gms.internal.ads.zzoo) r0     // Catch: java.lang.Throwable -> Lc6
            if (r0 == 0) goto L3c
            long r1 = com.google.android.gms.internal.ads.zzoo.zzb(r0)     // Catch: java.lang.Throwable -> Lc6
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L3c
            int r0 = com.google.android.gms.internal.ads.zzoo.zza(r0)     // Catch: java.lang.Throwable -> Lc6
            int r1 = r10.zzc     // Catch: java.lang.Throwable -> Lc6
            if (r0 != r1) goto Lc4
        L3c:
            int r0 = r10.zzc     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzuk r1 = r10.zzd     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzoo r0 = r9.zzm(r0, r1)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r1 = r9.zzi     // Catch: java.lang.Throwable -> Lc6
            if (r1 != 0) goto L4e
            java.lang.String r1 = com.google.android.gms.internal.ads.zzoo.zzd(r0)     // Catch: java.lang.Throwable -> Lc6
            r9.zzi = r1     // Catch: java.lang.Throwable -> Lc6
        L4e:
            com.google.android.gms.internal.ads.zzuk r1 = r10.zzd     // Catch: java.lang.Throwable -> Lc6
            r2 = 1
            if (r1 == 0) goto L98
            boolean r3 = r1.zzb()     // Catch: java.lang.Throwable -> Lc6
            if (r3 == 0) goto L98
            java.lang.Object r3 = r1.zza     // Catch: java.lang.Throwable -> Lc6
            long r4 = r1.zzd     // Catch: java.lang.Throwable -> Lc6
            int r1 = r1.zzb     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzuk r6 = new com.google.android.gms.internal.ads.zzuk     // Catch: java.lang.Throwable -> Lc6
            r6.<init>(r3, r4, r1)     // Catch: java.lang.Throwable -> Lc6
            int r1 = r10.zzc     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzoo r1 = r9.zzm(r1, r6)     // Catch: java.lang.Throwable -> Lc6
            boolean r3 = com.google.android.gms.internal.ads.zzoo.zzi(r1)     // Catch: java.lang.Throwable -> Lc6
            if (r3 != 0) goto L98
            com.google.android.gms.internal.ads.zzoo.zzf(r1, r2)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzda r3 = r10.zzb     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzuk r4 = r10.zzd     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzcx r5 = r9.zzd     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r4 = r4.zza     // Catch: java.lang.Throwable -> Lc6
            r3.zzn(r4, r5)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzcx r3 = r9.zzd     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzuk r4 = r10.zzd     // Catch: java.lang.Throwable -> Lc6
            int r4 = r4.zzb     // Catch: java.lang.Throwable -> Lc6
            r3.zzi(r4)     // Catch: java.lang.Throwable -> Lc6
            r3 = 0
            long r5 = com.google.android.gms.internal.ads.zzfs.zzt(r3)     // Catch: java.lang.Throwable -> Lc6
            long r7 = com.google.android.gms.internal.ads.zzfs.zzt(r3)     // Catch: java.lang.Throwable -> Lc6
            long r5 = r5 + r7
            java.lang.Math.max(r3, r5)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzoo.zzd(r1)     // Catch: java.lang.Throwable -> Lc6
        L98:
            boolean r1 = com.google.android.gms.internal.ads.zzoo.zzi(r0)     // Catch: java.lang.Throwable -> Lc6
            if (r1 != 0) goto La4
            com.google.android.gms.internal.ads.zzoo.zzf(r0, r2)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzoo.zzd(r0)     // Catch: java.lang.Throwable -> Lc6
        La4:
            java.lang.String r1 = com.google.android.gms.internal.ads.zzoo.zzd(r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r3 = r9.zzi     // Catch: java.lang.Throwable -> Lc6
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> Lc6
            if (r1 == 0) goto Lc4
            boolean r1 = com.google.android.gms.internal.ads.zzoo.zzh(r0)     // Catch: java.lang.Throwable -> Lc6
            if (r1 != 0) goto Lc4
            com.google.android.gms.internal.ads.zzoo.zze(r0, r2)     // Catch: java.lang.Throwable -> Lc6
            com.google.android.gms.internal.ads.zzos r1 = r9.zzg     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = com.google.android.gms.internal.ads.zzoo.zzd(r0)     // Catch: java.lang.Throwable -> Lc6
            r1.zzc(r10, r0)     // Catch: java.lang.Throwable -> Lc6
            monitor-exit(r9)
            return
        Lc4:
            monitor-exit(r9)
            return
        Lc6:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzop.zzi(com.google.android.gms.internal.ads.zzmk):void");
    }

    @Override // com.google.android.gms.internal.ads.zzot
    public final synchronized void zzj(zzmk zzmkVar, int i2) {
        this.zzg.getClass();
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzoo zzooVar = (zzoo) it.next();
            if (zzooVar.zzk(zzmkVar)) {
                it.remove();
                if (zzooVar.zzf) {
                    boolean equals = zzooVar.zzb.equals(this.zzi);
                    boolean z = false;
                    if (i2 == 0 && equals && zzooVar.zzg) {
                        z = true;
                    }
                    if (equals) {
                        zzo(zzooVar);
                    }
                    this.zzg.zzd(zzmkVar, zzooVar.zzb, z);
                }
            }
        }
        zzp(zzmkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzot
    public final synchronized void zzk(zzmk zzmkVar) {
        this.zzg.getClass();
        zzda zzdaVar = this.zzh;
        this.zzh = zzmkVar.zzb;
        Iterator it = this.zze.values().iterator();
        while (it.hasNext()) {
            zzoo zzooVar = (zzoo) it.next();
            if (!zzooVar.zzl(zzdaVar, this.zzh) || zzooVar.zzk(zzmkVar)) {
                it.remove();
                if (zzooVar.zzf) {
                    if (zzooVar.zzb.equals(this.zzi)) {
                        zzo(zzooVar);
                    }
                    this.zzg.zzd(zzmkVar, zzooVar.zzb, false);
                }
            }
        }
        zzp(zzmkVar);
    }

    public zzop(zzfuo zzfuoVar) {
        this.zzf = zzfuoVar;
        this.zzc = new zzcz();
        this.zzd = new zzcx();
        this.zze = new HashMap();
        this.zzh = zzda.zza;
        this.zzj = -1L;
    }
}
