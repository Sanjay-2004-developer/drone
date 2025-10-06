package sg.bigo.ads.common.p466g;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: sg.bigo.ads.common.g.f */
/* loaded from: classes4.dex */
public interface InterfaceC9067f extends IInterface {

    /* renamed from: sg.bigo.ads.common.g.f$a */
    public static abstract class a extends Binder implements InterfaceC9067f {

        /* renamed from: sg.bigo.ads.common.g.f$a$a, reason: collision with other inner class name */
        static class C9487a implements InterfaceC9067f {

            /* renamed from: a */
            private IBinder f26290a;

            C9487a(IBinder iBinder) {
                this.f26290a = iBinder;
            }

            @Override // sg.bigo.ads.common.p466g.InterfaceC9067f
            /* renamed from: a */
            public final String mo30473a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    this.f26290a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f26290a;
            }

            @Override // sg.bigo.ads.common.p466g.InterfaceC9067f
            /* renamed from: b */
            public final boolean mo30474b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    this.f26290a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static InterfaceC9067f m30475a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC9067f)) ? new C9487a(iBinder) : (InterfaceC9067f) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 == 1) {
                parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                String a2 = mo30473a();
                parcel2.writeNoException();
                parcel2.writeString(a2);
                return true;
            }
            if (i2 != 2) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                return true;
            }
            parcel.enforceInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            boolean b2 = mo30474b();
            parcel2.writeNoException();
            parcel2.writeInt(b2 ? 1 : 0);
            return true;
        }
    }

    /* renamed from: a */
    String mo30473a();

    /* renamed from: b */
    boolean mo30474b();
}
