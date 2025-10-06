package sg.bigo.ads.common.e;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
final class c {

    static final class a implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        long f18472a;

        /* renamed from: b, reason: collision with root package name */
        boolean f18473b = false;

        /* renamed from: c, reason: collision with root package name */
        final LinkedBlockingQueue<IBinder> f18474c = new LinkedBlockingQueue<>(1);

        public a(long j2) {
            this.f18472a = j2;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f18474c.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    static final class b implements IInterface {

        /* renamed from: a, reason: collision with root package name */
        private IBinder f18475a;

        public b(IBinder iBinder) {
            this.f18475a = iBinder;
        }

        public final String a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f18475a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f18475a;
        }

        public final Boolean b() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z = true;
                obtain.writeInt(1);
                this.f18475a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() == 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public static sg.bigo.ads.common.a a(Context context, long j2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Google Play Services info can't be accessed from the main thread");
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            a aVar = new a(j2);
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                if (!context.bindService(intent, aVar, 1)) {
                    throw new IOException("Google Play connection failed");
                }
                try {
                    if (aVar.f18473b) {
                        throw new IllegalStateException();
                    }
                    aVar.f18473b = true;
                    b bVar = new b(aVar.f18474c.poll(aVar.f18472a, TimeUnit.MILLISECONDS));
                    String a2 = bVar.a();
                    Boolean b2 = bVar.b();
                    if (a2 != null && b2 != null) {
                        return new sg.bigo.ads.common.a(a2, b2.booleanValue());
                    }
                    context.unbindService(aVar);
                    return null;
                } catch (Exception e2) {
                    throw e2;
                }
            } finally {
                context.unbindService(aVar);
            }
        } catch (Exception e3) {
            throw e3;
        }
    }
}
