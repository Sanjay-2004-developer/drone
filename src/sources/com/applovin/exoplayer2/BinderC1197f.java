package com.applovin.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.f */
/* loaded from: classes.dex */
public final class BinderC1197f extends Binder {

    /* renamed from: ah */
    private static final int f3770ah;

    /* renamed from: ai */
    private final AbstractC0992s<Bundle> f3771ai;

    static {
        f3770ah = C1392ai.acV >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    @Override // android.os.Binder
    protected boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 != 1) {
            return super.onTransact(i2, parcel, parcel2, i3);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f3771ai.size();
        int readInt = parcel.readInt();
        while (readInt < size && parcel2.dataSize() < f3770ah) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.f3771ai.get(readInt));
            readInt++;
        }
        parcel2.writeInt(readInt < size ? 2 : 0);
        return true;
    }

    /* renamed from: a */
    public static AbstractC0992s<Bundle> m4528a(IBinder iBinder) {
        int readInt;
        AbstractC0992s.a m3515gc = AbstractC0992s.m3515gc();
        int i2 = 1;
        int i3 = 0;
        while (i2 != 0) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInt(i3);
                try {
                    iBinder.transact(1, obtain, obtain2, 0);
                    while (true) {
                        readInt = obtain2.readInt();
                        if (readInt == 1) {
                            m3515gc.mo3504t((Bundle) C1383a.checkNotNull(obtain2.readBundle()));
                            i3++;
                        }
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    i2 = readInt;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        }
        return m3515gc.m3522gd();
    }
}
