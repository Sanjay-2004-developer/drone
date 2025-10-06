package com.vungle.ads.internal.model;

import com.ironsource.environment.globaldata.C6894a;
import com.vungle.ads.internal.model.DeviceNode;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: DeviceNode.kt */
@Metadata(m29323d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m29324d2 = {"com/vungle/ads/internal/model/DeviceNode.AndroidAmazonExt.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/vungle/ads/internal/model/DeviceNode$AndroidAmazonExt;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "vungle-ads_release"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* loaded from: classes4.dex */
public final class DeviceNode$AndroidAmazonExt$$serializer implements GeneratedSerializer<DeviceNode.AndroidAmazonExt> {
    public static final DeviceNode$AndroidAmazonExt$$serializer INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        DeviceNode$AndroidAmazonExt$$serializer deviceNode$AndroidAmazonExt$$serializer = new DeviceNode$AndroidAmazonExt$$serializer();
        INSTANCE = deviceNode$AndroidAmazonExt$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode.AndroidAmazonExt", deviceNode$AndroidAmazonExt$$serializer, 19);
        pluginGeneratedSerialDescriptor.addElement("android_id", true);
        pluginGeneratedSerialDescriptor.addElement("is_google_play_services_available", true);
        pluginGeneratedSerialDescriptor.addElement("app_set_id", true);
        pluginGeneratedSerialDescriptor.addElement("battery_level", true);
        pluginGeneratedSerialDescriptor.addElement("battery_state", true);
        pluginGeneratedSerialDescriptor.addElement("battery_saver_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("connection_type", true);
        pluginGeneratedSerialDescriptor.addElement("connection_type_detail", true);
        pluginGeneratedSerialDescriptor.addElement("locale", true);
        pluginGeneratedSerialDescriptor.addElement(IjkMediaMeta.IJKM_KEY_LANGUAGE, true);
        pluginGeneratedSerialDescriptor.addElement("time_zone", true);
        pluginGeneratedSerialDescriptor.addElement("volume_level", true);
        pluginGeneratedSerialDescriptor.addElement("sound_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("is_tv", true);
        pluginGeneratedSerialDescriptor.addElement("sd_card_available", true);
        pluginGeneratedSerialDescriptor.addElement("is_sideload_enabled", true);
        pluginGeneratedSerialDescriptor.addElement("os_name", true);
        pluginGeneratedSerialDescriptor.addElement(C6894a.f14692v0, true);
        pluginGeneratedSerialDescriptor.addElement("amazonAdvertisingId", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private DeviceNode$AndroidAmazonExt$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), FloatSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), FloatSerializer.INSTANCE, IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public DeviceNode.AndroidAmazonExt deserialize(Decoder decoder) {
        Object obj;
        Object obj2;
        boolean z;
        float f2;
        int i2;
        int i3;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        boolean z2;
        boolean z3;
        Object obj7;
        Object obj8;
        Object obj9;
        int i4;
        Object obj10;
        Object obj11;
        int i5;
        float f3;
        Object obj12;
        int i6;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder beginStructure = decoder.beginStructure(descriptor2);
        if (beginStructure.decodeSequentially()) {
            Object decodeNullableSerializableElement = beginStructure.decodeNullableSerializableElement(descriptor2, 0, StringSerializer.INSTANCE, null);
            boolean decodeBooleanElement = beginStructure.decodeBooleanElement(descriptor2, 1);
            Object decodeNullableSerializableElement2 = beginStructure.decodeNullableSerializableElement(descriptor2, 2, StringSerializer.INSTANCE, null);
            float decodeFloatElement = beginStructure.decodeFloatElement(descriptor2, 3);
            Object decodeNullableSerializableElement3 = beginStructure.decodeNullableSerializableElement(descriptor2, 4, StringSerializer.INSTANCE, null);
            int decodeIntElement = beginStructure.decodeIntElement(descriptor2, 5);
            obj6 = beginStructure.decodeNullableSerializableElement(descriptor2, 6, StringSerializer.INSTANCE, null);
            obj9 = beginStructure.decodeNullableSerializableElement(descriptor2, 7, StringSerializer.INSTANCE, null);
            Object decodeNullableSerializableElement4 = beginStructure.decodeNullableSerializableElement(descriptor2, 8, StringSerializer.INSTANCE, null);
            Object decodeNullableSerializableElement5 = beginStructure.decodeNullableSerializableElement(descriptor2, 9, StringSerializer.INSTANCE, null);
            Object decodeNullableSerializableElement6 = beginStructure.decodeNullableSerializableElement(descriptor2, 10, StringSerializer.INSTANCE, null);
            float decodeFloatElement2 = beginStructure.decodeFloatElement(descriptor2, 11);
            int decodeIntElement2 = beginStructure.decodeIntElement(descriptor2, 12);
            boolean decodeBooleanElement2 = beginStructure.decodeBooleanElement(descriptor2, 13);
            i4 = beginStructure.decodeIntElement(descriptor2, 14);
            boolean decodeBooleanElement3 = beginStructure.decodeBooleanElement(descriptor2, 15);
            obj3 = decodeNullableSerializableElement3;
            obj8 = beginStructure.decodeNullableSerializableElement(descriptor2, 16, StringSerializer.INSTANCE, null);
            z3 = decodeBooleanElement;
            i5 = 524287;
            obj10 = decodeNullableSerializableElement2;
            z = decodeBooleanElement2;
            f2 = decodeFloatElement2;
            i2 = decodeIntElement;
            i3 = decodeIntElement2;
            f3 = decodeFloatElement;
            obj2 = decodeNullableSerializableElement4;
            obj7 = decodeNullableSerializableElement6;
            obj5 = decodeNullableSerializableElement5;
            obj4 = beginStructure.decodeNullableSerializableElement(descriptor2, 17, StringSerializer.INSTANCE, null);
            obj = beginStructure.decodeNullableSerializableElement(descriptor2, 18, StringSerializer.INSTANCE, null);
            obj11 = decodeNullableSerializableElement;
            z2 = decodeBooleanElement3;
        } else {
            int i7 = 18;
            int i8 = 0;
            Object obj13 = null;
            Object obj14 = null;
            Object obj15 = null;
            Object obj16 = null;
            obj = null;
            Object obj17 = null;
            Object obj18 = null;
            Object obj19 = null;
            obj2 = null;
            Object obj20 = null;
            Object obj21 = null;
            int i9 = 0;
            boolean z4 = false;
            boolean z5 = false;
            float f4 = 0.0f;
            z = false;
            f2 = 0.0f;
            i2 = 0;
            i3 = 0;
            boolean z6 = true;
            while (z6) {
                int decodeElementIndex = beginStructure.decodeElementIndex(descriptor2);
                switch (decodeElementIndex) {
                    case -1:
                        i7 = 18;
                        z6 = false;
                    case 0:
                        obj12 = obj15;
                        i8 |= 1;
                        obj21 = beginStructure.decodeNullableSerializableElement(descriptor2, 0, StringSerializer.INSTANCE, obj21);
                        obj15 = obj12;
                        i7 = 18;
                    case 1:
                        obj12 = obj15;
                        z5 = beginStructure.decodeBooleanElement(descriptor2, 1);
                        i8 |= 2;
                        obj15 = obj12;
                        i7 = 18;
                    case 2:
                        obj12 = obj15;
                        obj13 = beginStructure.decodeNullableSerializableElement(descriptor2, 2, StringSerializer.INSTANCE, obj13);
                        i8 |= 4;
                        obj15 = obj12;
                        i7 = 18;
                    case 3:
                        obj12 = obj15;
                        f4 = beginStructure.decodeFloatElement(descriptor2, 3);
                        i8 |= 8;
                        obj15 = obj12;
                        i7 = 18;
                    case 4:
                        obj12 = obj15;
                        obj16 = beginStructure.decodeNullableSerializableElement(descriptor2, 4, StringSerializer.INSTANCE, obj16);
                        i8 |= 16;
                        obj15 = obj12;
                        i7 = 18;
                    case 5:
                        obj12 = obj15;
                        i2 = beginStructure.decodeIntElement(descriptor2, 5);
                        i8 |= 32;
                        obj15 = obj12;
                        i7 = 18;
                    case 6:
                        obj12 = obj15;
                        obj20 = beginStructure.decodeNullableSerializableElement(descriptor2, 6, StringSerializer.INSTANCE, obj20);
                        i8 |= 64;
                        obj15 = obj12;
                        i7 = 18;
                    case 7:
                        obj12 = obj15;
                        obj14 = beginStructure.decodeNullableSerializableElement(descriptor2, 7, StringSerializer.INSTANCE, obj14);
                        i8 |= 128;
                        obj15 = obj12;
                        i7 = 18;
                    case 8:
                        obj12 = obj15;
                        obj2 = beginStructure.decodeNullableSerializableElement(descriptor2, 8, StringSerializer.INSTANCE, obj2);
                        i8 |= 256;
                        obj15 = obj12;
                        i7 = 18;
                    case 9:
                        obj12 = obj15;
                        obj19 = beginStructure.decodeNullableSerializableElement(descriptor2, 9, StringSerializer.INSTANCE, obj19);
                        i8 |= 512;
                        obj15 = obj12;
                        i7 = 18;
                    case 10:
                        obj12 = obj15;
                        obj18 = beginStructure.decodeNullableSerializableElement(descriptor2, 10, StringSerializer.INSTANCE, obj18);
                        i8 |= 1024;
                        obj15 = obj12;
                        i7 = 18;
                    case 11:
                        f2 = beginStructure.decodeFloatElement(descriptor2, 11);
                        i8 |= 2048;
                        i7 = 18;
                    case 12:
                        i3 = beginStructure.decodeIntElement(descriptor2, 12);
                        i8 |= 4096;
                        i7 = 18;
                    case 13:
                        z = beginStructure.decodeBooleanElement(descriptor2, 13);
                        i8 |= 8192;
                        i7 = 18;
                    case 14:
                        i8 |= 16384;
                        i9 = beginStructure.decodeIntElement(descriptor2, 14);
                        i7 = 18;
                    case 15:
                        z4 = beginStructure.decodeBooleanElement(descriptor2, 15);
                        i8 |= 32768;
                        i7 = 18;
                    case 16:
                        obj15 = beginStructure.decodeNullableSerializableElement(descriptor2, 16, StringSerializer.INSTANCE, obj15);
                        i6 = 65536;
                        i8 |= i6;
                        i7 = 18;
                    case 17:
                        obj17 = beginStructure.decodeNullableSerializableElement(descriptor2, 17, StringSerializer.INSTANCE, obj17);
                        i6 = 131072;
                        i8 |= i6;
                        i7 = 18;
                    case 18:
                        obj = beginStructure.decodeNullableSerializableElement(descriptor2, i7, StringSerializer.INSTANCE, obj);
                        i8 |= 262144;
                    default:
                        throw new UnknownFieldException(decodeElementIndex);
                }
            }
            Object obj22 = obj15;
            obj3 = obj16;
            obj4 = obj17;
            obj5 = obj19;
            obj6 = obj20;
            z2 = z4;
            z3 = z5;
            obj7 = obj18;
            obj8 = obj22;
            obj9 = obj14;
            i4 = i9;
            obj10 = obj13;
            obj11 = obj21;
            i5 = i8;
            f3 = f4;
        }
        beginStructure.endStructure(descriptor2);
        return new DeviceNode.AndroidAmazonExt(i5, (String) obj11, z3, (String) obj10, f3, (String) obj3, i2, (String) obj6, (String) obj9, (String) obj2, (String) obj5, (String) obj7, f2, i3, z, i4, z2, (String) obj8, (String) obj4, (String) obj, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, DeviceNode.AndroidAmazonExt value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder beginStructure = encoder.beginStructure(descriptor2);
        DeviceNode.AndroidAmazonExt.write$Self(value, beginStructure, descriptor2);
        beginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
