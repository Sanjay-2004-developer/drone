package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzxw extends zzyb implements zzma {
    public static final /* synthetic */ int zzb = 0;
    private static final zzfyd zzc = zzfyd.zzb(new Comparator() { // from class: com.google.android.gms.internal.ads.zzwv
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer num = (Integer) obj;
            Integer num2 = (Integer) obj2;
            int i2 = zzxw.zzb;
            if (num.intValue() == -1) {
                return num2.intValue() == -1 ? 0 : -1;
            }
            if (num2.intValue() == -1) {
                return 1;
            }
            return num.intValue() - num2.intValue();
        }
    });
    private static final zzfyd zzd = zzfyd.zzb(new Comparator() { // from class: com.google.android.gms.internal.ads.zzww
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int i2 = zzxw.zzb;
            return 0;
        }
    });
    public final Context zza;
    private final Object zze;
    private final boolean zzf;
    private zzxk zzg;
    private zzxp zzh;
    private zzk zzi;
    private final zzwr zzj;

    public zzxw(Context context) {
        zzwr zzwrVar = new zzwr();
        zzxk zzd2 = zzxk.zzd(context);
        this.zze = new Object();
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzj = zzwrVar;
        this.zzg = zzd2;
        this.zzi = zzk.zza;
        boolean z = false;
        if (context != null && zzfs.zzI(context)) {
            z = true;
        }
        this.zzf = z;
        if (!z && context != null && zzfs.zza >= 32) {
            this.zzh = zzxp.zza(context);
        }
        if (this.zzg.zzR && context == null) {
            zzez.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    protected static int zza(zzam zzamVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzamVar.zzd)) {
            return 4;
        }
        String zzg = zzg(str);
        String zzg2 = zzg(zzamVar.zzd);
        if (zzg2 == null || zzg == null) {
            return (z && zzg2 == null) ? 1 : 0;
        }
        if (zzg2.startsWith(zzg) || zzg.startsWith(zzg2)) {
            return 3;
        }
        int i2 = zzfs.zza;
        return zzg2.split("-", 2)[0].equals(zzg.split("-", 2)[0]) ? 2 : 0;
    }

    protected static String zzg(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C7963C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0053, code lost:
    
        if (r1 != 3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ boolean zzl(com.google.android.gms.internal.ads.zzxw r8, com.google.android.gms.internal.ads.zzam r9) {
        /*
            java.lang.Object r0 = r8.zze
            monitor-enter(r0)
            com.google.android.gms.internal.ads.zzxk r1 = r8.zzg     // Catch: java.lang.Throwable -> L8f
            boolean r1 = r1.zzR     // Catch: java.lang.Throwable -> L8f
            r2 = 1
            if (r1 == 0) goto L8d
            boolean r1 = r8.zzf     // Catch: java.lang.Throwable -> L8f
            if (r1 != 0) goto L8d
            int r1 = r9.zzz     // Catch: java.lang.Throwable -> L8f
            r3 = 2
            if (r1 <= r3) goto L8d
            java.lang.String r1 = r9.zzm     // Catch: java.lang.Throwable -> L8f
            r4 = 32
            r5 = 0
            if (r1 != 0) goto L1b
            goto L65
        L1b:
            int r6 = r1.hashCode()     // Catch: java.lang.Throwable -> L8f
            r7 = 3
            switch(r6) {
                case -2123537834: goto L42;
                case 187078296: goto L38;
                case 187078297: goto L2e;
                case 1504578661: goto L24;
                default: goto L23;
            }
        L23:
            goto L4c
        L24:
            java.lang.String r6 = "audio/eac3"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L4c
            r1 = 1
            goto L4d
        L2e:
            java.lang.String r6 = "audio/ac4"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L4c
            r1 = 3
            goto L4d
        L38:
            java.lang.String r6 = "audio/ac3"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L4c
            r1 = 0
            goto L4d
        L42:
            java.lang.String r6 = "audio/eac3-joc"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L4c
            r1 = 2
            goto L4d
        L4c:
            r1 = -1
        L4d:
            if (r1 == 0) goto L56
            if (r1 == r2) goto L56
            if (r1 == r3) goto L56
            if (r1 == r7) goto L56
            goto L65
        L56:
            int r1 = com.google.android.gms.internal.ads.zzfs.zza     // Catch: java.lang.Throwable -> L8f
            if (r1 < r4) goto L8d
            com.google.android.gms.internal.ads.zzxp r1 = r8.zzh     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L8d
            boolean r1 = r1.zzg()     // Catch: java.lang.Throwable -> L8f
            if (r1 != 0) goto L65
            goto L8d
        L65:
            int r1 = com.google.android.gms.internal.ads.zzfs.zza     // Catch: java.lang.Throwable -> L8f
            if (r1 < r4) goto L8c
            com.google.android.gms.internal.ads.zzxp r1 = r8.zzh     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L8c
            boolean r3 = r1.zzg()     // Catch: java.lang.Throwable -> L8f
            if (r3 == 0) goto L8c
            boolean r1 = r1.zze()     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L8c
            com.google.android.gms.internal.ads.zzxp r1 = r8.zzh     // Catch: java.lang.Throwable -> L8f
            boolean r1 = r1.zzf()     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L8c
            com.google.android.gms.internal.ads.zzxp r1 = r8.zzh     // Catch: java.lang.Throwable -> L8f
            com.google.android.gms.internal.ads.zzk r8 = r8.zzi     // Catch: java.lang.Throwable -> L8f
            boolean r8 = r1.zzd(r8, r9)     // Catch: java.lang.Throwable -> L8f
            if (r8 == 0) goto L8c
            goto L8d
        L8c:
            r2 = 0
        L8d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8f
            return r2
        L8f:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8f
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxw.zzl(com.google.android.gms.internal.ads.zzxw, com.google.android.gms.internal.ads.zzam):boolean");
    }

    protected static boolean zzn(int i2, boolean z) {
        int i3 = i2 & 7;
        if (i3 != 4) {
            return z && i3 == 3;
        }
        return true;
    }

    private static void zzt(zzwl zzwlVar, zzdj zzdjVar, Map map) {
        for (int i2 = 0; i2 < zzwlVar.zzc; i2++) {
            if (((zzde) zzdjVar.zzC.get(zzwlVar.zzb(i2))) != null) {
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzu() {
        boolean z;
        zzxp zzxpVar;
        synchronized (this.zze) {
            z = false;
            if (this.zzg.zzR && !this.zzf && zzfs.zza >= 32 && (zzxpVar = this.zzh) != null && zzxpVar.zzg()) {
                z = true;
            }
        }
        if (z) {
            zzs();
        }
    }

    private static final Pair zzv(int i2, zzya zzyaVar, int[][][] iArr, zzxr zzxrVar, Comparator comparator) {
        List arrayList;
        zzya zzyaVar2 = zzyaVar;
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        while (i3 < 2) {
            if (i2 == zzyaVar2.zzc(i3)) {
                zzwl zzd2 = zzyaVar2.zzd(i3);
                for (int i4 = 0; i4 < zzd2.zzc; i4++) {
                    zzdc zzb2 = zzd2.zzb(i4);
                    List zza = zzxrVar.zza(i3, zzb2, iArr[i3][i4]);
                    int i5 = zzb2.zzb;
                    int i6 = 1;
                    boolean[] zArr = new boolean[1];
                    int i7 = 0;
                    while (true) {
                        int i8 = zzb2.zzb;
                        if (i7 <= 0) {
                            int i9 = i7 + 1;
                            zzxs zzxsVar = (zzxs) zza.get(i7);
                            int zzb3 = zzxsVar.zzb();
                            if (!zArr[i7] && zzb3 != 0) {
                                if (zzb3 != i6) {
                                    arrayList = new ArrayList();
                                    arrayList.add(zzxsVar);
                                    int i10 = i9;
                                    while (true) {
                                        int i11 = zzb2.zzb;
                                        if (i10 > 0) {
                                            break;
                                        }
                                        zzxs zzxsVar2 = (zzxs) zza.get(i10);
                                        if (zzxsVar2.zzb() == 2 && zzxsVar.zzc(zzxsVar2)) {
                                            arrayList.add(zzxsVar2);
                                            zArr[i10] = true;
                                        }
                                        i10++;
                                    }
                                } else {
                                    arrayList = zzfwu.zzm(zzxsVar);
                                }
                                arrayList2.add(arrayList);
                            }
                            i7 = i9;
                            i6 = 1;
                        }
                    }
                }
            }
            i3++;
            zzyaVar2 = zzyaVar;
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList2, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i12 = 0; i12 < list.size(); i12++) {
            iArr2[i12] = ((zzxs) list.get(i12)).zzc;
        }
        zzxs zzxsVar3 = (zzxs) list.get(0);
        return Pair.create(new zzxx(zzxsVar3.zzb, iArr2, 0), Integer.valueOf(zzxsVar3.zza));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzyb
    protected final Pair zzb(zzya zzyaVar, int[][][] iArr, final int[] iArr2, zzuk zzukVar, zzda zzdaVar) throws zzit {
        final zzxk zzxkVar;
        int i2;
        final boolean z;
        int i3;
        int[] iArr3;
        int length;
        zzxy zza;
        zzxp zzxpVar;
        synchronized (this.zze) {
            zzxkVar = this.zzg;
            if (zzxkVar.zzR && zzfs.zza >= 32 && (zzxpVar = this.zzh) != null) {
                Looper myLooper = Looper.myLooper();
                zzef.zzb(myLooper);
                zzxpVar.zzb(this, myLooper);
            }
        }
        int i4 = 2;
        zzxx[] zzxxVarArr = new zzxx[2];
        zzdh zzdhVar = zzxkVar.zzv;
        Pair zzv = zzv(2, zzyaVar, iArr, new zzxr() { // from class: com.google.android.gms.internal.ads.zzxa
            /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
            @Override // com.google.android.gms.internal.ads.zzxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List zza(int r19, com.google.android.gms.internal.ads.zzdc r20, int[] r21) {
                /*
                    Method dump skipped, instructions count: 203
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxa.zza(int, com.google.android.gms.internal.ads.zzdc, int[]):java.util.List");
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxb
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                List list = (List) obj;
                List list2 = (List) obj2;
                return zzfwj.zzj().zzc((zzxv) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxt
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxv.zzd((zzxv) obj3, (zzxv) obj4);
                    }
                }), (zzxv) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxt
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxv.zzd((zzxv) obj3, (zzxv) obj4);
                    }
                }), new Comparator() { // from class: com.google.android.gms.internal.ads.zzxt
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxv.zzd((zzxv) obj3, (zzxv) obj4);
                    }
                }).zzb(list.size(), list2.size()).zzc((zzxv) Collections.max(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxu
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxv.zza((zzxv) obj3, (zzxv) obj4);
                    }
                }), (zzxv) Collections.max(list2, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxu
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxv.zza((zzxv) obj3, (zzxv) obj4);
                    }
                }), new Comparator() { // from class: com.google.android.gms.internal.ads.zzxu
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return zzxv.zza((zzxv) obj3, (zzxv) obj4);
                    }
                }).zza();
            }
        });
        if (zzv != null) {
            zzxxVarArr[((Integer) zzv.second).intValue()] = (zzxx) zzv.first;
        }
        int i5 = 0;
        while (true) {
            i2 = 1;
            if (i5 >= 2) {
                z = false;
                break;
            }
            if (zzyaVar.zzc(i5) == 2 && zzyaVar.zzd(i5).zzc > 0) {
                z = true;
                break;
            }
            i5++;
        }
        Pair zzv2 = zzv(1, zzyaVar, iArr, new zzxr() { // from class: com.google.android.gms.internal.ads.zzwy
            @Override // com.google.android.gms.internal.ads.zzxr
            public final List zza(int i6, zzdc zzdcVar, int[] iArr4) {
                final zzxw zzxwVar = zzxw.this;
                zzftz zzftzVar = new zzftz() { // from class: com.google.android.gms.internal.ads.zzwx
                    @Override // com.google.android.gms.internal.ads.zzftz
                    public final boolean zza(Object obj) {
                        return zzxw.zzl(zzxw.this, (zzam) obj);
                    }
                };
                int i7 = iArr2[i6];
                zzfwr zzfwrVar = new zzfwr();
                int i8 = 0;
                while (true) {
                    int i9 = zzdcVar.zzb;
                    if (i8 > 0) {
                        return zzfwrVar.zzi();
                    }
                    int i10 = i8;
                    zzfwrVar.zzf(new zzxe(i6, zzdcVar, i10, zzxkVar, iArr4[i8], z, zzftzVar, i7));
                    i8++;
                }
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzwz
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((zzxe) Collections.max((List) obj)).zza((zzxe) Collections.max((List) obj2));
            }
        });
        if (zzv2 != null) {
            zzxxVarArr[((Integer) zzv2.second).intValue()] = (zzxx) zzv2.first;
        }
        final String str = zzv2 == null ? null : ((zzxx) zzv2.first).zza.zzb(((zzxx) zzv2.first).zzb[0]).zzd;
        zzdh zzdhVar2 = zzxkVar.zzv;
        int i6 = 3;
        Pair zzv3 = zzv(3, zzyaVar, iArr, new zzxr() { // from class: com.google.android.gms.internal.ads.zzxc
            @Override // com.google.android.gms.internal.ads.zzxr
            public final List zza(int i7, zzdc zzdcVar, int[] iArr4) {
                int i8 = zzxw.zzb;
                zzfwr zzfwrVar = new zzfwr();
                int i9 = 0;
                while (true) {
                    int i10 = zzdcVar.zzb;
                    if (i9 > 0) {
                        return zzfwrVar.zzi();
                    }
                    int i11 = i9;
                    zzfwrVar.zzf(new zzxq(i7, zzdcVar, i11, zzxk.this, iArr4[i9], str));
                    i9++;
                }
            }
        }, new Comparator() { // from class: com.google.android.gms.internal.ads.zzxd
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((zzxq) ((List) obj).get(0)).zza((zzxq) ((List) obj2).get(0));
            }
        });
        if (zzv3 != null) {
            zzxxVarArr[((Integer) zzv3.second).intValue()] = (zzxx) zzv3.first;
        }
        int i7 = 0;
        while (i7 < i4) {
            int zzc2 = zzyaVar.zzc(i7);
            if (zzc2 != i4 && zzc2 != i2 && zzc2 != i6) {
                zzwl zzd2 = zzyaVar.zzd(i7);
                int[][] iArr4 = iArr[i7];
                zzdh zzdhVar3 = zzxkVar.zzv;
                zzdc zzdcVar = null;
                zzxf zzxfVar = null;
                for (int i8 = 0; i8 < zzd2.zzc; i8++) {
                    zzdc zzb2 = zzd2.zzb(i8);
                    int[] iArr5 = iArr4[i8];
                    char c2 = 0;
                    while (true) {
                        int i9 = zzb2.zzb;
                        if (c2 <= 0) {
                            if (zzn(iArr5[0], zzxkVar.zzS)) {
                                zzxf zzxfVar2 = new zzxf(zzb2.zzb(0), iArr5[0]);
                                if (zzxfVar == null || zzxfVar2.compareTo(zzxfVar) > 0) {
                                    zzxfVar = zzxfVar2;
                                    zzdcVar = zzb2;
                                }
                            }
                            c2 = 1;
                        }
                    }
                }
                zzxxVarArr[i7] = zzdcVar == null ? null : new zzxx(zzdcVar, new int[]{0}, 0);
            }
            i7++;
            i4 = 2;
            i2 = 1;
            i6 = 3;
        }
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < 2; i10++) {
            zzt(zzyaVar.zzd(i10), zzxkVar, hashMap);
        }
        zzt(zzyaVar.zze(), zzxkVar, hashMap);
        for (int i11 = 0; i11 < 2; i11++) {
            if (((zzde) hashMap.get(Integer.valueOf(zzyaVar.zzc(i11)))) != null) {
                throw null;
            }
        }
        int i12 = 0;
        for (int i13 = 2; i12 < i13; i13 = 2) {
            zzwl zzd3 = zzyaVar.zzd(i12);
            if (zzxkVar.zzg(i12, zzd3)) {
                if (zzxkVar.zze(i12, zzd3) != null) {
                    throw null;
                }
                zzxxVarArr[i12] = null;
            }
            i12++;
        }
        for (int i14 = 0; i14 < 2; i14++) {
            int zzc3 = zzyaVar.zzc(i14);
            if (zzxkVar.zzf(i14) || zzxkVar.zzD.contains(Integer.valueOf(zzc3))) {
                zzxxVarArr[i14] = null;
            }
        }
        zzwr zzwrVar = this.zzj;
        zzym zzq = zzq();
        zzfwu zzf = zzws.zzf(zzxxVarArr);
        int i15 = 2;
        zzxy[] zzxyVarArr = new zzxy[2];
        int i16 = 0;
        while (i16 < i15) {
            zzxx zzxxVar = zzxxVarArr[i16];
            if (zzxxVar == null || (length = (iArr3 = zzxxVar.zzb).length) == 0) {
                i3 = i16;
            } else {
                if (length == 1) {
                    zza = new zzxz(zzxxVar.zza, iArr3[0], 0, 0, null);
                    i3 = i16;
                } else {
                    i3 = i16;
                    zza = zzwrVar.zza(zzxxVar.zza, iArr3, 0, zzq, (zzfwu) zzf.get(i16));
                }
                zzxyVarArr[i3] = zza;
            }
            i16 = i3 + 1;
            i15 = 2;
        }
        zzmc[] zzmcVarArr = new zzmc[i15];
        for (int i17 = 0; i17 < i15; i17++) {
            zzmcVarArr[i17] = (zzxkVar.zzf(i17) || zzxkVar.zzD.contains(Integer.valueOf(zzyaVar.zzc(i17))) || (zzyaVar.zzc(i17) != -2 && zzxyVarArr[i17] == null)) ? null : zzmc.zza;
        }
        boolean z2 = zzxkVar.zzT;
        zzdh zzdhVar4 = zzxkVar.zzv;
        return Pair.create(zzmcVarArr, zzxyVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final zzma zzc() {
        return this;
    }

    public final zzxk zzd() {
        zzxk zzxkVar;
        synchronized (this.zze) {
            zzxkVar = this.zzg;
        }
        return zzxkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzi() {
        zzxp zzxpVar;
        synchronized (this.zze) {
            if (zzfs.zza >= 32 && (zzxpVar = this.zzh) != null) {
                zzxpVar.zzc();
            }
        }
        super.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzj(zzk zzkVar) {
        boolean z;
        synchronized (this.zze) {
            z = !this.zzi.equals(zzkVar);
            this.zzi = zzkVar;
        }
        if (z) {
            zzu();
        }
    }

    public final void zzk(zzxi zzxiVar) {
        boolean z;
        zzxk zzxkVar = new zzxk(zzxiVar);
        synchronized (this.zze) {
            z = !this.zzg.equals(zzxkVar);
            this.zzg = zzxkVar;
        }
        if (z) {
            if (zzxkVar.zzR && this.zza == null) {
                zzez.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            zzs();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final boolean zzm() {
        return true;
    }
}
