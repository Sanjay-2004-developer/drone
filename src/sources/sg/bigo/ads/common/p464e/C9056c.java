package sg.bigo.ads.common.p464e;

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
import sg.bigo.ads.common.C9022a;

/* renamed from: sg.bigo.ads.common.e.c */
/* loaded from: classes4.dex */
final class C9056c {

    /* renamed from: sg.bigo.ads.common.e.c$a */
    static final class a implements ServiceConnection {

        /* renamed from: a */
        long f26244a;

        /* renamed from: b */
        boolean f26245b = false;

        /* renamed from: c */
        final LinkedBlockingQueue<IBinder> f26246c = new LinkedBlockingQueue<>(1);

        public a(long j2) {
            this.f26244a = j2;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f26246c.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: sg.bigo.ads.common.e.c$b */
    static final class b implements IInterface {

        /* renamed from: a */
        private IBinder f26247a;

        public b(IBinder iBinder) {
            this.f26247a = iBinder;
        }

        /* renamed from: a */
        public final String m30434a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f26247a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f26247a;
        }

        /* renamed from: b */
        public final Boolean m30435b() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z = true;
                obtain.writeInt(1);
                this.f26247a.transact(2, obtain, obtain2, 0);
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

    /* renamed from: a */
    public static C9022a m30433a(Context context, long j2) {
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
                    if (aVar.f26245b) {
                        throw new IllegalStateException();
                    }
                    aVar.f26245b = true;
                    b bVar = new b(aVar.f26246c.poll(aVar.f26244a, TimeUnit.MILLISECONDS));
                    String m30434a = bVar.m30434a();
                    Boolean m30435b = bVar.m30435b();
                    if (m30434a != null && m30435b != null) {
                        return new C9022a(m30434a, m30435b.booleanValue());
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
