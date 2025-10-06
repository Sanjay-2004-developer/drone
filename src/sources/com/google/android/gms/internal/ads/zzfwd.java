package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzfwd extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();

    @CheckForNull
    transient int[] zza;

    @CheckForNull
    transient Object[] zzb;

    @CheckForNull
    transient Object[] zzc;

    @CheckForNull
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;

    @CheckForNull
    private transient Set zzh;

    @CheckForNull
    private transient Set zzi;

    @CheckForNull
    private transient Collection zzj;

    zzfwd() {
        zzm(3);
    }

    static /* synthetic */ Object zzh(zzfwd zzfwdVar) {
        Object obj = zzfwdVar.zze;
        obj.getClass();
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzp() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzq(@CheckForNull Object obj) {
        if (zzo()) {
            return -1;
        }
        int zzb = zzfwm.zzb(obj);
        int zzp = zzp();
        Object obj2 = this.zze;
        obj2.getClass();
        int zzc = zzfwe.zzc(obj2, zzb & zzp);
        if (zzc != 0) {
            int i2 = ~zzp;
            int i3 = zzb & i2;
            do {
                int i4 = zzc - 1;
                int[] iArr = this.zza;
                iArr.getClass();
                int i5 = iArr[i4];
                if ((i5 & i2) == i3) {
                    Object[] objArr = this.zzb;
                    objArr.getClass();
                    if (zzftt.zza(obj, objArr[i4])) {
                        return i4;
                    }
                }
                zzc = i5 & zzp;
            } while (zzc != 0);
        }
        return -1;
    }

    private final int zzr(int i2, int i3, int i4, int i5) {
        int i6 = i3 - 1;
        Object zzd2 = zzfwe.zzd(i3);
        if (i5 != 0) {
            zzfwe.zze(zzd2, i4 & i6, i5 + 1);
        }
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        for (int i7 = 0; i7 <= i2; i7++) {
            int zzc = zzfwe.zzc(obj, i7);
            while (zzc != 0) {
                int i8 = zzc - 1;
                int i9 = iArr[i8];
                int i10 = ((~i2) & i9) | i7;
                int i11 = i10 & i6;
                int zzc2 = zzfwe.zzc(zzd2, i11);
                zzfwe.zze(zzd2, i11, zzc);
                iArr[i8] = ((~i6) & i10) | (zzc2 & i6);
                zzc = i9 & i2;
            }
        }
        this.zze = zzd2;
        zzt(i6);
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzs(@CheckForNull Object obj) {
        if (!zzo()) {
            int zzp = zzp();
            Object obj2 = this.zze;
            obj2.getClass();
            int[] iArr = this.zza;
            iArr.getClass();
            Object[] objArr = this.zzb;
            objArr.getClass();
            int zzb = zzfwe.zzb(obj, null, zzp, obj2, iArr, objArr, null);
            if (zzb != -1) {
                Object[] objArr2 = this.zzc;
                objArr2.getClass();
                Object obj3 = objArr2[zzb];
                zzn(zzb, zzp);
                this.zzg--;
                zzl();
                return obj3;
            }
        }
        return zzd;
    }

    private final void zzt(int i2) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i2)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzo()) {
            return;
        }
        zzl();
        Map zzj = zzj();
        if (zzj != null) {
            this.zzf = zzfzi.zzb(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            zzj.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Object[] objArr = this.zzb;
        objArr.getClass();
        Arrays.fill(objArr, 0, this.zzg, (Object) null);
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        Arrays.fill(objArr2, 0, this.zzg, (Object) null);
        Object obj = this.zze;
        obj.getClass();
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        int[] iArr = this.zza;
        iArr.getClass();
        Arrays.fill(iArr, 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        Map zzj = zzj();
        return zzj != null ? zzj.containsKey(obj) : zzq(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        Map zzj = zzj();
        if (zzj != null) {
            return zzj.containsValue(obj);
        }
        for (int i2 = 0; i2 < this.zzg; i2++) {
            Object[] objArr = this.zzc;
            objArr.getClass();
            if (zzftt.zza(obj, objArr[i2])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzi;
        if (set != null) {
            return set;
        }
        zzfvx zzfvxVar = new zzfvx(this);
        this.zzi = zzfvxVar;
        return zzfvxVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Map zzj = zzj();
        if (zzj != null) {
            return zzj.get(obj);
        }
        int zzq = zzq(obj);
        if (zzq == -1) {
            return null;
        }
        Object[] objArr = this.zzc;
        objArr.getClass();
        return objArr[zzq];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzh;
        if (set != null) {
            return set;
        }
        zzfwa zzfwaVar = new zzfwa(this);
        this.zzh = zzfwaVar;
        return zzfwaVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object put(Object obj, Object obj2) {
        int min;
        if (zzo()) {
            zzfty.zzj(zzo(), "Arrays already allocated");
            int i2 = this.zzf;
            int max = Math.max(i2 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.zze = zzfwe.zzd(max2);
            zzt(max2 - 1);
            this.zza = new int[i2];
            this.zzb = new Object[i2];
            this.zzc = new Object[i2];
        }
        Map zzj = zzj();
        if (zzj != null) {
            return zzj.put(obj, obj2);
        }
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int i3 = this.zzg;
        int i4 = i3 + 1;
        int zzb = zzfwm.zzb(obj);
        int zzp = zzp();
        int i5 = zzb & zzp;
        Object obj3 = this.zze;
        obj3.getClass();
        int zzc = zzfwe.zzc(obj3, i5);
        if (zzc != 0) {
            int i6 = ~zzp;
            int i7 = zzb & i6;
            int i8 = 0;
            while (true) {
                int i9 = zzc - 1;
                int i10 = iArr[i9];
                int i11 = i10 & i6;
                if (i11 == i7 && zzftt.zza(obj, objArr[i9])) {
                    Object obj4 = objArr2[i9];
                    objArr2[i9] = obj2;
                    return obj4;
                }
                int i12 = i10 & zzp;
                i8++;
                if (i12 != 0) {
                    zzc = i12;
                } else {
                    if (i8 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(zzp() + 1, 1.0f);
                        int zze = zze();
                        while (zze >= 0) {
                            Object[] objArr3 = this.zzb;
                            objArr3.getClass();
                            Object obj5 = objArr3[zze];
                            Object[] objArr4 = this.zzc;
                            objArr4.getClass();
                            linkedHashMap.put(obj5, objArr4[zze]);
                            zze = zzf(zze);
                        }
                        this.zze = linkedHashMap;
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = null;
                        zzl();
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i4 > zzp) {
                        zzp = zzr(zzp, zzfwe.zza(zzp), zzb, i3);
                    } else {
                        iArr[i9] = (i4 & zzp) | i11;
                    }
                }
            }
        } else if (i4 > zzp) {
            zzp = zzr(zzp, zzfwe.zza(zzp), zzb, i3);
        } else {
            Object obj6 = this.zze;
            obj6.getClass();
            zzfwe.zze(obj6, i5, i4);
        }
        int[] iArr2 = this.zza;
        iArr2.getClass();
        int length = iArr2.length;
        if (i4 > length && (min = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            int[] iArr3 = this.zza;
            iArr3.getClass();
            this.zza = Arrays.copyOf(iArr3, min);
            Object[] objArr5 = this.zzb;
            objArr5.getClass();
            this.zzb = Arrays.copyOf(objArr5, min);
            Object[] objArr6 = this.zzc;
            objArr6.getClass();
            this.zzc = Arrays.copyOf(objArr6, min);
        }
        int i13 = (~zzp) & zzb;
        int[] iArr4 = this.zza;
        iArr4.getClass();
        iArr4[i3] = i13;
        Object[] objArr7 = this.zzb;
        objArr7.getClass();
        objArr7[i3] = obj;
        Object[] objArr8 = this.zzc;
        objArr8.getClass();
        objArr8[i3] = obj2;
        this.zzg = i4;
        zzl();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object remove(@CheckForNull Object obj) {
        Map zzj = zzj();
        if (zzj != null) {
            return zzj.remove(obj);
        }
        Object zzs = zzs(obj);
        if (zzs == zzd) {
            return null;
        }
        return zzs;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map zzj = zzj();
        return zzj != null ? zzj.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzfwc zzfwcVar = new zzfwc(this);
        this.zzj = zzfwcVar;
        return zzfwcVar;
    }

    final int zze() {
        return isEmpty() ? -1 : 0;
    }

    final int zzf(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.zzg) {
            return i3;
        }
        return -1;
    }

    @CheckForNull
    final Map zzj() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    final void zzl() {
        this.zzf += 32;
    }

    final void zzm(int i2) {
        this.zzf = zzfzi.zzb(8, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    final void zzn(int i2, int i3) {
        Object obj = this.zze;
        obj.getClass();
        int[] iArr = this.zza;
        iArr.getClass();
        Object[] objArr = this.zzb;
        objArr.getClass();
        Object[] objArr2 = this.zzc;
        objArr2.getClass();
        int size = size() - 1;
        if (i2 >= size) {
            objArr[i2] = null;
            objArr2[i2] = null;
            iArr[i2] = 0;
            return;
        }
        int i4 = i2 + 1;
        Object obj2 = objArr[size];
        objArr[i2] = obj2;
        objArr2[i2] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        iArr[i2] = iArr[size];
        iArr[size] = 0;
        int zzb = zzfwm.zzb(obj2) & i3;
        int zzc = zzfwe.zzc(obj, zzb);
        int i5 = size + 1;
        if (zzc == i5) {
            zzfwe.zze(obj, zzb, i4);
            return;
        }
        while (true) {
            int i6 = zzc - 1;
            int i7 = iArr[i6];
            int i8 = i7 & i3;
            if (i8 == i5) {
                iArr[i6] = (i7 & (~i3)) | (i3 & i4);
                return;
            }
            zzc = i8;
        }
    }

    final boolean zzo() {
        return this.zze == null;
    }

    zzfwd(int i2) {
        zzm(8);
    }
}
