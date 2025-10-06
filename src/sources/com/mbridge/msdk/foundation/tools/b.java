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
/* loaded from: classes3.dex */
public final class b {

    /* compiled from: AdvertisingIdClient.java */
    public final class a {

        /* renamed from: b, reason: collision with root package name */
        private final String f14212b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f14213c;

        a(String str, boolean z) {
            this.f14212b = str;
            this.f14213c = z;
        }

        public final String a() {
            return this.f14212b;
        }

        public final boolean b() {
            return this.f14213c;
        }
    }

    public final a a(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            ServiceConnectionC0270b serviceConnectionC0270b = new ServiceConnectionC0270b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, serviceConnectionC0270b, 1)) {
                try {
                    try {
                        c cVar = new c(serviceConnectionC0270b.a());
                        return new a(cVar.a(), cVar.a(true));
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    context.unbindService(serviceConnectionC0270b);
                }
            }
            throw new IOException("Google Play connection failed");
        } catch (Exception e3) {
            throw e3;
        }
    }

    /* compiled from: AdvertisingIdClient.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.b$b, reason: collision with other inner class name */
    private final class ServiceConnectionC0270b implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        boolean f14214a;

        /* renamed from: c, reason: collision with root package name */
        private final LinkedBlockingQueue<IBinder> f14216c;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        private ServiceConnectionC0270b() {
            this.f14214a = false;
            this.f14216c = new LinkedBlockingQueue<>(1);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f14216c.put(iBinder);
            } catch (InterruptedException e2) {
                aa.d("AdvertisingIdClient", e2.getMessage());
            }
        }

        public final IBinder a() throws InterruptedException {
            if (this.f14214a) {
                throw new IllegalStateException();
            }
            this.f14214a = true;
            return this.f14216c.take();
        }
    }

    /* compiled from: AdvertisingIdClient.java */
    private final class c implements IInterface {

        /* renamed from: b, reason: collision with root package name */
        private IBinder f14218b;

        public c(IBinder iBinder) {
            this.f14218b = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f14218b;
        }

        public final String a() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f14218b.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } catch (Throwable th) {
                try {
                    aa.d("AdvertisingIdClient", th.getMessage());
                    obtain2.recycle();
                    obtain.recycle();
                    return null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public final boolean a(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            boolean z2 = false;
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(z ? 1 : 0);
                this.f14218b.transact(2, obtain, obtain2, 0);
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
