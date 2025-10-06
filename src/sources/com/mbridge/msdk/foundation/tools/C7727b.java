package com.mbridge.msdk.foundation.tools;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: AdvertisingIdClient.java */
/* renamed from: com.mbridge.msdk.foundation.tools.b */
/* loaded from: classes3.dex */
public final class C7727b {

    /* compiled from: AdvertisingIdClient.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.b$a */
    public final class a {

        /* renamed from: b */
        private final String f21121b;

        /* renamed from: c */
        private final boolean f21122c;

        a(String str, boolean z) {
            this.f21121b = str;
            this.f21122c = z;
        }

        /* renamed from: a */
        public final String m26339a() {
            return this.f21121b;
        }

        /* renamed from: b */
        public final boolean m26340b() {
            return this.f21122c;
        }
    }

    /* renamed from: a */
    public final a m26338a(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            b bVar = new b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, bVar, 1)) {
                try {
                    try {
                        c cVar = new c(bVar.m26341a());
                        return new a(cVar.m26342a(), cVar.m26343a(true));
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    context.unbindService(bVar);
                }
            }
            throw new IOException("Google Play connection failed");
        } catch (Exception e3) {
            throw e3;
        }
    }

    /* compiled from: AdvertisingIdClient.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.b$b */
    private final class b implements ServiceConnection {

        /* renamed from: a */
        boolean f21123a;

        /* renamed from: c */
        private final LinkedBlockingQueue<IBinder> f21125c;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        private b() {
            this.f21123a = false;
            this.f21125c = new LinkedBlockingQueue<>(1);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f21125c.put(iBinder);
            } catch (InterruptedException e2) {
                C7712aa.m26198d("AdvertisingIdClient", e2.getMessage());
            }
        }

        /* renamed from: a */
        public final IBinder m26341a() throws InterruptedException {
            if (this.f21123a) {
                throw new IllegalStateException();
            }
            this.f21123a = true;
            return this.f21125c.take();
        }
    }

    /* compiled from: AdvertisingIdClient.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.b$c */
    private final class c implements IInterface {

        /* renamed from: b */
        private IBinder f21127b;

        public c(IBinder iBinder) {
            this.f21127b = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f21127b;
        }

        /* renamed from: a */
        public final String m26342a() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f21127b.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } catch (Throwable th) {
                try {
                    C7712aa.m26198d("AdvertisingIdClient", th.getMessage());
                    obtain2.recycle();
                    obtain.recycle();
                    return null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public final boolean m26343a(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            boolean z2 = false;
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(z ? 1 : 0);
                this.f21127b.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() != 0) {
                    z2 = true;
                }
            } finally {
                try {
                    return z2;
                } finally {
                }
            }
            return z2;
        }
    }
}
