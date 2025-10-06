package kotlinx.coroutines.channels;

import com.adcolony.sdk.AdColonyUserMetadata;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;

/* compiled from: Deprecated.kt */
@Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = 48)
@DebugMetadata(m29348c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m29349f = "Deprecated.kt", m29350i = {0, 0, 1, 1}, m29351l = {Opcodes.FCMPL, Opcodes.DCMPG}, m29352m = "singleOrNull", m29353n = {"$this$consume$iv", "iterator", "$this$consume$iv", AdColonyUserMetadata.USER_SINGLE}, m29354s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes4.dex */
final class ChannelsKt__DeprecatedKt$singleOrNull$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    ChannelsKt__DeprecatedKt$singleOrNull$1(Continuation<? super ChannelsKt__DeprecatedKt$singleOrNull$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object singleOrNull;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        singleOrNull = ChannelsKt__DeprecatedKt.singleOrNull(null, this);
        return singleOrNull;
    }
}
