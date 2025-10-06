package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzail implements zzace, zzade {
    public static final zzacl zza = new zzacl() { // from class: com.google.android.gms.internal.ads.zzaij
        @Override // com.google.android.gms.internal.ads.zzacl
        public final /* synthetic */ zzace[] zza(Uri uri, Map map) {
            int i2 = zzack.zza;
            zzacl zzaclVar = zzail.zza;
            return new zzace[]{new zzail(0)};
        }
    };
    private final zzfj zzb;
    private final zzfj zzc;
    private final zzfj zzd;
    private final zzfj zze;
    private final ArrayDeque zzf;
    private final zzain zzg;
    private final List zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private int zzl;
    private zzfj zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private boolean zzr;
    private zzach zzs;
    private zzaik[] zzt;
    private long[][] zzu;
    private int zzv;
    private long zzw;
    private int zzx;
    private zzago zzy;

    public zzail() {
        this(0);
    }

    private static int zzf(int i2) {
        if (i2 != 1751476579) {
            return i2 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static int zzi(zzais zzaisVar, long j2) {
        int zza2 = zzaisVar.zza(j2);
        return zza2 == -1 ? zzaisVar.zzb(j2) : zza2;
    }

    private static long zzj(zzais zzaisVar, long j2, long j3) {
        int zzi = zzi(zzaisVar, j2);
        return zzi == -1 ? j3 : Math.min(zzaisVar.zzc[zzi], j3);
    }

    private final void zzk() {
        this.zzi = 0;
        this.zzl = 0;
    }

    private final void zzl(long j2) throws zzcf {
        zzcb zzcbVar;
        long j3;
        List list;
        int i2;
        int i3;
        zzcb zzcbVar2;
        int i4;
        zzacu zzacuVar;
        while (!this.zzf.isEmpty() && ((zzahq) this.zzf.peek()).zza == j2) {
            zzahq zzahqVar = (zzahq) this.zzf.pop();
            if (zzahqVar.zzd == 1836019574) {
                ArrayList arrayList = new ArrayList();
                int i5 = this.zzx;
                zzacu zzacuVar2 = new zzacu();
                zzahr zzb = zzahqVar.zzb(1969517665);
                if (zzb != null) {
                    zzcb zzb2 = zzaia.zzb(zzb);
                    zzacuVar2.zzb(zzb2);
                    zzcbVar = zzb2;
                } else {
                    zzcbVar = null;
                }
                zzahq zza2 = zzahqVar.zza(1835365473);
                zzcb zza3 = zza2 != null ? zzaia.zza(zza2) : null;
                zzca[] zzcaVarArr = new zzca[1];
                zzahr zzb3 = zzahqVar.zzb(1836476516);
                zzb3.getClass();
                boolean z = i5 == 1;
                zzcaVarArr[0] = zzaia.zzc(zzb3.zza);
                zzcb zzcbVar3 = new zzcb(C7963C.TIME_UNSET, zzcaVarArr);
                zzcb zzcbVar4 = zzcbVar;
                long j4 = -9223372036854775807L;
                List zzd = zzaia.zzd(zzahqVar, zzacuVar2, C7963C.TIME_UNSET, null, false, z, new zzftn() { // from class: com.google.android.gms.internal.ads.zzaii
                    @Override // com.google.android.gms.internal.ads.zzftn
                    public final Object apply(Object obj) {
                        zzaip zzaipVar = (zzaip) obj;
                        zzacl zzaclVar = zzail.zza;
                        return zzaipVar;
                    }
                });
                int size = zzd.size();
                long j5 = -9223372036854775807L;
                int i6 = -1;
                int i7 = 0;
                while (true) {
                    j3 = 0;
                    if (i7 >= size) {
                        break;
                    }
                    zzais zzaisVar = (zzais) zzd.get(i7);
                    if (zzaisVar.zzb == 0) {
                        list = zzd;
                        i2 = size;
                        zzacuVar = zzacuVar2;
                    } else {
                        zzaip zzaipVar = zzaisVar.zza;
                        list = zzd;
                        long j6 = zzaipVar.zze;
                        if (j6 == j4) {
                            j6 = zzaisVar.zzh;
                        }
                        long max = Math.max(j5, j6);
                        i2 = size;
                        zzaik zzaikVar = new zzaik(zzaipVar, zzaisVar, this.zzs.zzw(i7, zzaipVar.zzb));
                        int i8 = MimeTypes.AUDIO_TRUEHD.equals(zzaipVar.zzf.zzm) ? zzaisVar.zze * 16 : zzaisVar.zze + 30;
                        zzak zzb4 = zzaipVar.zzf.zzb();
                        zzb4.zzN(i8);
                        if (zzaipVar.zzb != 2 || j6 <= 0) {
                            i3 = 1;
                        } else {
                            int i9 = zzaisVar.zzb;
                            i3 = 1;
                            if (i9 > 1) {
                                zzb4.zzG(i9 / (j6 / 1000000.0f));
                            }
                        }
                        int i10 = zzaipVar.zzb;
                        int i11 = zzaih.zzb;
                        if (i10 == i3 && zzacuVar2.zza()) {
                            zzb4.zzE(zzacuVar2.zza);
                            zzb4.zzF(zzacuVar2.zzb);
                        }
                        int i12 = zzaipVar.zzb;
                        zzcb[] zzcbVarArr = new zzcb[3];
                        if (this.zzh.isEmpty()) {
                            i4 = 0;
                            zzcbVar2 = null;
                        } else {
                            zzcbVar2 = new zzcb(this.zzh);
                            i4 = 0;
                        }
                        zzcbVarArr[i4] = zzcbVar2;
                        zzcbVarArr[i3] = zzcbVar4;
                        zzcbVarArr[2] = zzcbVar3;
                        zzacuVar = zzacuVar2;
                        zzcb zzcbVar5 = new zzcb(C7963C.TIME_UNSET, new zzca[i4]);
                        if (zza3 != null) {
                            for (int i13 = 0; i13 < zza3.zza(); i13++) {
                                zzca zzb5 = zza3.zzb(i13);
                                if (zzb5 instanceof zzfw) {
                                    zzfw zzfwVar = (zzfw) zzb5;
                                    if (!zzfwVar.zza.equals("com.android.capture.fps")) {
                                        zzcbVar5 = zzcbVar5.zzc(zzfwVar);
                                    } else if (i12 == 2) {
                                        zzcbVar5 = zzcbVar5.zzc(zzfwVar);
                                    }
                                }
                            }
                        }
                        for (int i14 = 0; i14 < 3; i14++) {
                            zzcbVar5 = zzcbVar5.zzd(zzcbVarArr[i14]);
                        }
                        if (zzcbVar5.zza() > 0) {
                            zzb4.zzO(zzcbVar5);
                        }
                        zzaikVar.zzc.zzl(zzb4.zzac());
                        if (zzaipVar.zzb == 2 && i6 == -1) {
                            i6 = arrayList.size();
                        }
                        arrayList.add(zzaikVar);
                        j5 = max;
                    }
                    i7++;
                    zzacuVar2 = zzacuVar;
                    zzd = list;
                    size = i2;
                    j4 = C7963C.TIME_UNSET;
                }
                this.zzv = i6;
                this.zzw = j5;
                zzaik[] zzaikVarArr = (zzaik[]) arrayList.toArray(new zzaik[0]);
                this.zzt = zzaikVarArr;
                int length = zzaikVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i15 = 0; i15 < zzaikVarArr.length; i15++) {
                    jArr[i15] = new long[zzaikVarArr[i15].zzb.zzb];
                    jArr2[i15] = zzaikVarArr[i15].zzb.zzf[0];
                }
                int i16 = 0;
                while (i16 < zzaikVarArr.length) {
                    long j7 = Long.MAX_VALUE;
                    int i17 = -1;
                    for (int i18 = 0; i18 < zzaikVarArr.length; i18++) {
                        if (!zArr[i18]) {
                            long j8 = jArr2[i18];
                            if (j8 <= j7) {
                                i17 = i18;
                                j7 = j8;
                            }
                        }
                    }
                    int i19 = iArr[i17];
                    long[] jArr3 = jArr[i17];
                    jArr3[i19] = j3;
                    zzais zzaisVar2 = zzaikVarArr[i17].zzb;
                    j3 += zzaisVar2.zzd[i19];
                    int i20 = i19 + 1;
                    iArr[i17] = i20;
                    if (i20 < jArr3.length) {
                        jArr2[i17] = zzaisVar2.zzf[i20];
                    } else {
                        zArr[i17] = true;
                        i16++;
                    }
                }
                this.zzu = jArr;
                this.zzs.zzD();
                this.zzs.zzO(this);
                this.zzf.clear();
                this.zzi = 2;
            } else if (!this.zzf.isEmpty()) {
                ((zzahq) this.zzf.peek()).zzc(zzahqVar);
            }
        }
        if (this.zzi != 2) {
            zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final long zza() {
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzc(zzach zzachVar) {
        this.zzs = zzachVar;
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final void zzd(long j2, long j3) {
        this.zzf.clear();
        this.zzl = 0;
        this.zzn = -1;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        if (j2 == 0) {
            zzk();
            return;
        }
        for (zzaik zzaikVar : this.zzt) {
            zzais zzaisVar = zzaikVar.zzb;
            int zza2 = zzaisVar.zza(j3);
            if (zza2 == -1) {
                zza2 = zzaisVar.zzb(j3);
            }
            zzaikVar.zze = zza2;
            zzadl zzadlVar = zzaikVar.zzd;
            if (zzadlVar != null) {
                zzadlVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzace
    public final boolean zze(zzacf zzacfVar) throws IOException {
        return zzaio.zzb(zzacfVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadc zzg(long j2) {
        long j3;
        long j4;
        int zzb;
        zzaik[] zzaikVarArr = this.zzt;
        if (zzaikVarArr.length == 0) {
            zzadf zzadfVar = zzadf.zza;
            return new zzadc(zzadfVar, zzadfVar);
        }
        int i2 = this.zzv;
        long j5 = -1;
        if (i2 != -1) {
            zzais zzaisVar = zzaikVarArr[i2].zzb;
            int zzi = zzi(zzaisVar, j2);
            if (zzi == -1) {
                zzadf zzadfVar2 = zzadf.zza;
                return new zzadc(zzadfVar2, zzadfVar2);
            }
            long j6 = zzaisVar.zzf[zzi];
            j3 = zzaisVar.zzc[zzi];
            if (j6 >= j2 || zzi >= zzaisVar.zzb - 1 || (zzb = zzaisVar.zzb(j2)) == -1 || zzb == zzi) {
                j4 = -9223372036854775807L;
            } else {
                j4 = zzaisVar.zzf[zzb];
                j5 = zzaisVar.zzc[zzb];
            }
            j2 = j6;
        } else {
            j3 = Long.MAX_VALUE;
            j4 = -9223372036854775807L;
        }
        int i3 = 0;
        while (true) {
            zzaik[] zzaikVarArr2 = this.zzt;
            if (i3 >= zzaikVarArr2.length) {
                break;
            }
            if (i3 != this.zzv) {
                zzais zzaisVar2 = zzaikVarArr2[i3].zzb;
                long zzj = zzj(zzaisVar2, j2, j3);
                if (j4 != C7963C.TIME_UNSET) {
                    j5 = zzj(zzaisVar2, j4, j5);
                }
                j3 = zzj;
            }
            i3++;
        }
        zzadf zzadfVar3 = new zzadf(j2, j3);
        return j4 == C7963C.TIME_UNSET ? new zzadc(zzadfVar3, zzadfVar3) : new zzadc(zzadfVar3, new zzadf(j4, j5));
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final boolean zzh() {
        return true;
    }

    public zzail(int i2) {
        this.zzi = 0;
        this.zzg = new zzain();
        this.zzh = new ArrayList();
        this.zze = new zzfj(16);
        this.zzf = new ArrayDeque();
        this.zzb = new zzfj(zzgg.zza);
        this.zzc = new zzfj(4);
        this.zzd = new zzfj();
        this.zzn = -1;
        this.zzs = zzach.zza;
        this.zzt = new zzaik[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x038a, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0081 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzace
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zzb(com.google.android.gms.internal.ads.zzacf r33, com.google.android.gms.internal.ads.zzadb r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzail.zzb(com.google.android.gms.internal.ads.zzacf, com.google.android.gms.internal.ads.zzadb):int");
    }
}
