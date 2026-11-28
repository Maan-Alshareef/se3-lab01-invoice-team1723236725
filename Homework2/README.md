# Homework2 - Design Patterns

نظام إدارة طلبات متجر إلكتروني بسيط بلغة Java (Console Application).

## 1. طريقة التشغيل

استخدم **JDK 21 أو أحدث** (تم التحقق من الترجمة والتشغيل عملياً باستخدام JDK 25). افتح مجلد `Homework2` في VS Code، ثم افتح الطرفية من Terminal → New Terminal وتأكد من وجود مجلد `src` في المسار الحالي.

للتحقق من بيئة Java، نفّذ:

```powershell
java -version
javac -version
```

ثم نفّذ الأوامر التالية للترجمة والتشغيل:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -d out -sourcepath src src/shop/Main.java
java -cp out shop.Main
```

<div dir="rtl" align="right">
<table dir="rtl" align="right">
  <thead>
    <tr>
      <th align="right">الرقم</th>
      <th align="right">العملية</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="right" dir="ltr">1</td>
      <td align="right" dir="rtl">أنشئ طلباً وأدخل مبلغه بالدولار، مثل <code dir="ltr">49.95</code>. يصبح الطلب الجديد هو الطلب النشط.</td>
    </tr>
    <tr>
      <td align="right" dir="ltr">2</td>
      <td align="right" dir="rtl">اختر البطاقة (1)، أو الدفع عند الاستلام (2)، أو PayPal (3). يمكنك تغيير اختيارك قبل الدفع.</td>
    </tr>
    <tr>
      <td align="right" dir="ltr">3</td>
      <td align="right" dir="rtl">اختر <strong dir="ltr">Pay only</strong> (1) للانتقال إلى <code dir="ltr">Paid</code>، أو <strong dir="ltr">Full checkout</strong> (2) لفحص المخزون والدفع والشحن وإرسال الإشعار. ينتهي المسار الكامل عند <code dir="ltr">Shipped</code>.</td>
    </tr>
    <tr>
      <td align="right" dir="ltr">4</td>
      <td align="right" dir="rtl">اشحن طلباً مدفوعاً عند تجربة المسار اليدوي.</td>
    </tr>
    <tr>
      <td align="right" dir="ltr">5</td>
      <td align="right" dir="rtl">أكّد تسليم الطلب المشحون.</td>
    </tr>
    <tr>
      <td align="right" dir="ltr">6</td>
      <td align="right" dir="rtl">ألغِ الطلب. يسمح المشروع بالإلغاء في حالتي <code dir="ltr">Pending</code> و<code dir="ltr">Paid</code>.</td>
    </tr>
    <tr>
      <td align="right" dir="ltr">7</td>
      <td align="right" dir="rtl">اعرض رقم الطلب ومبلغه وحالته. عند تكرار العرض يظهر أثر التخزين المؤقت.</td>
    </tr>
    <tr>
      <td align="right" dir="ltr">8</td>
      <td align="right" dir="rtl">اخرج من البرنامج.</td>
    </tr>
  </tbody>
</table>
<br clear="all">
</div>

الدفع والمخزون والشحن والإشعار خدمات محاكاة محلية. عند اختيار الدفع عند الاستلام، تعبّر حالة `Paid` في دورة الحالات المطلوبة عن **قبول ترتيب الدفع**. يطبع البرنامج بوضوح أن تحصيل المبلغ يكون عند التسليم.

## 2. جدول الأنماط

| النمط | الأصناف والواجهات المشاركة | ملفات الكود | المشكلة التي يحلّها |
| --- | --- | --- | --- |
| State | `Order`، `OrderState`، `BaseOrderState`، `PendingState`، `PaidState`، `ShippedState`، `DeliveredState`، `CancelledState` | [Order.java](src/shop/order/Order.java) · [OrderState.java](src/shop/order/OrderState.java) · [BaseOrderState.java](src/shop/order/BaseOrderState.java) · [PendingState.java](src/shop/order/PendingState.java) · [PaidState.java](src/shop/order/PaidState.java) · [ShippedState.java](src/shop/order/ShippedState.java) · [DeliveredState.java](src/shop/order/DeliveredState.java) · [CancelledState.java](src/shop/order/CancelledState.java) | تفوَّض العملية إلى الحالة الحالية. تسمح كل حالة بانتقالاتها فقط، وتأتي رسائل الرفض المشتركة من الصنف الأساسي. |
| Strategy | `PaymentContext`، `PaymentStrategy`، `CardPayment`، `CashOnDelivery`، `PayPalAdapter` | [PaymentContext.java](src/shop/payment/PaymentContext.java) · [PaymentStrategy.java](src/shop/payment/PaymentStrategy.java) · [CardPayment.java](src/shop/payment/CardPayment.java) · [CashOnDelivery.java](src/shop/payment/CashOnDelivery.java) · [PayPalAdapter.java](src/shop/payment/PayPalAdapter.java) | تتغير طريقة دفع الطلب أثناء التشغيل. ينفّذ السياق الدفع باستدعاء واحد على الاستراتيجية المختارة. |
| Adapter | `PayPalAdapter` و`ExternalPayPalLib` و`PaymentStrategy` | [PayPalAdapter.java](src/shop/payment/PayPalAdapter.java) · [ExternalPayPalLib.java](src/shop/external/ExternalPayPalLib.java) · [PaymentStrategy.java](src/shop/payment/PaymentStrategy.java) | يترجم المحوّل استدعاء `pay(amount)` إلى `makeTransaction(amount, "USD")` الذي تتوقعه المكتبة الخارجية. |
| Decorator | `OrderService`، `InMemoryOrderService`، `OrderServiceDecorator`، `LoggingOrderService`، `CachingOrderService` | [OrderService.java](src/shop/service/OrderService.java) · [InMemoryOrderService.java](src/shop/service/InMemoryOrderService.java) · [OrderServiceDecorator.java](src/shop/service/OrderServiceDecorator.java) · [LoggingOrderService.java](src/shop/service/LoggingOrderService.java) · [CachingOrderService.java](src/shop/service/CachingOrderService.java) | تضيف الطبقتان التسجيل وحفظ نتيجة البحث إلى خدمة الطلبات. تحفظ الذاكرة المؤقتة مرجع الطلب نفسه، لذلك يبقى عرض الحالة محدثاً. |
| Facade | `CheckoutFacade`، `InventoryService`، `ShippingService`، `NotificationService`، `Order` | [CheckoutFacade.java](src/shop/checkout/CheckoutFacade.java) · [InventoryService.java](src/shop/checkout/InventoryService.java) · [ShippingService.java](src/shop/checkout/ShippingService.java) · [NotificationService.java](src/shop/checkout/NotificationService.java) · [Order.java](src/shop/order/Order.java) | يستدعي البرنامج `checkout.placeOrder(order)` مرة واحدة، وتتولى الواجهة تنسيق خطوات الشراء بالترتيب. |

يحدّد **Strategy** طريقة تنفيذ الدفع. يحلّ **Adapter** اختلاف التواقيع بين واجهتين. يجمع `PayPalAdapter` الدورين لأنه طريقة دفع يستطيع العميل اختيارها، وهو أيضاً الصنف الذي يكيّف استدعاء المكتبة. [ملف الشرح المختصر (PDF)](docs/patterns-ar.pdf)

## 3. مخطط UML

يوضح المخطط الكلاسات والواجهات في المشروع، والعلاقات بينها، مع تحديد الأنماط الخمسة: State وStrategy وAdapter وDecorator وFacade.

![UML Class Diagram](docs/order-system.png)

[عرض المخطط بالحجم الكامل](docs/order-system.png)

## 4. مثال تشغيل ونتائج الاختبارات

وثّقنا تسعة سيناريوهات من التشغيل الفعلي في VS Code باستخدام Java 25. الصور التالية هي لقطات التشغيل الأصلية.

تعرض الصور طرق الدفع الثلاث والانتقالات الممنوعة، بالإضافة إلى تبديل طريقة الدفع والتسجيل والتخزين المؤقت والإلغاء ومنع الدفع المتكرر ومعالجة المدخلات.

### 01. الدفع بالبطاقة المصرفية

طلب بقيمة 100 USD؛ قبول الدفع بالبطاقة ثم الشحن والتسليم، وعرض الحالة النهائية Delivered.

![الدفع بالبطاقة المصرفية](docs/screenshots/01-card.png)

[عرض الصورة الأصلية](docs/screenshots/01-card.png)

### 02. الدفع عند الاستلام

طلب بقيمة 200 USD؛ تأكيد تحصيل المبلغ عند التسليم ثم الشحن والتسليم، وعرض Delivered.

![الدفع عند الاستلام](docs/screenshots/02-cash-on-delivery.png)

[عرض الصورة الأصلية](docs/screenshots/02-cash-on-delivery.png)

### 03. PayPal والشراء الكامل (Facade)

طلب بقيمة 300 USD؛ فحص المخزون، قبول معاملة PayPal التجريبية، الشحن والإشعار باستدعاء الشراء الكامل، ثم تأكيد التسليم.

![PayPal والشراء الكامل (Facade)](docs/screenshots/03-paypal.png)

[عرض الصورة الأصلية](docs/screenshots/03-paypal.png)

### 04. منع الانتقالات غير المسموحة (State)

طلب بقيمة 400 USD؛ رفض الشحن والتسليم من Pending، وبقاء الحالة Pending بعد المحاولتين.

![منع الانتقالات غير المسموحة (State)](docs/screenshots/04-invalid-transition.png)

[عرض الصورة الأصلية](docs/screenshots/04-invalid-transition.png)

### 05. تبديل استراتيجية الدفع (Strategy)

طلب بقيمة 500 USD؛ تبديل Card إلى Cash on delivery ثم PayPal للطلب نفسه، وتنفيذ الدفع مرة واحدة بالطريقة الأخيرة والوصول إلى Paid.

![تبديل استراتيجية الدفع (Strategy)](docs/screenshots/05-strategy-switch.png)

[عرض الصورة الأصلية](docs/screenshots/05-strategy-switch.png)

### 06. التسجيل والتخزين المؤقت (Decorator)

طلب بقيمة 600 USD؛ تسجيل الإنشاء والبحث، Cache Miss في البحث الأول وCache Hit في البحثين التاليين.

![التسجيل والتخزين المؤقت (Decorator)](docs/screenshots/06-decorator.png)

[عرض الصورة الأصلية](docs/screenshots/06-decorator.png)

### 07. الإلغاء قبل الدفع وبعده (State)

الطلب الأول 700 USD: Pending إلى Cancelled ورفض الشحن والتسليم. الطلب الثاني 750 USD: Paid إلى Cancelled ورفض الشحن. اللقطة الكاملة تعرض القسمين.

![الإلغاء قبل الدفع وبعده (State)](docs/screenshots/07-cancelled-state.png)

[عرض الصورة الأصلية](docs/screenshots/07-cancelled-state.png)

### 08. منع الدفع المتكرر وتغيير الطريقة بعد الدفع

طلب بقيمة 800 USD؛ رفض الدفع دون طريقة، نجاح Card مرة واحدة، ثم رفض الدفع مرة ثانية وتغيير الطريقة بعد Paid.

![منع الدفع المتكرر وتغيير الطريقة بعد الدفع](docs/screenshots/08-duplicate-payment.png)

[عرض الصورة الأصلية](docs/screenshots/08-duplicate-payment.png)

### 09. التحقق من المدخلات ومعالجة الأخطاء

رفض خيارات قائمة غير صحيحة ونص بدلاً من الرقم، ورفض مبالغ -100 وNaN وInfinity، وقبول 900 USD. رفض طريقة الدفع ونوع عملية الدفع غير الصالحين ورفض التسليم من Pending؛ استمرار البرنامج والخروج الطبيعي.

![التحقق من المدخلات ومعالجة الأخطاء](docs/screenshots/09-invalid-input.png)

[عرض الصورة الأصلية](docs/screenshots/09-invalid-input.png)

### نتائج التحقق العملي

نجحت السيناريوهات التسعة الموثقة أعلاه. وفي اختبارات إضافية تحققنا من رفض المبلغ الصفري ورفض الإلغاء بعد الشحن أو التسليم. الصفر في الصورة التاسعة هو خيار غير صالح في القائمة. جميع عمليات الدفع والخدمات في المشروع محاكاة محلية.

## 5. أسماء الطلاب والأرقام الجامعية ورقم المجموعة

**رقم المجموعة:** 51

**اسم الفريق:** `team 51`

<div dir="rtl" align="right">
<table dir="rtl" align="right">
  <thead>
    <tr>
      <th align="right">الاسم الثلاثي</th>
      <th align="right">الرقم الجامعي</th>
      <th align="right">حساب GitHub</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="right" dir="rtl">معن حمد الشريف</td>
      <td align="right" dir="ltr">1723236725</td>
      <td align="right" dir="ltr">Maan-Alshareef</td>
    </tr>
    <tr>
      <td align="right" dir="rtl">وليد خالد شروف</td>
      <td align="right" dir="ltr">1719011096</td>
      <td align="right" dir="ltr">-</td>
    </tr>
    <tr>
      <td align="right" dir="rtl">مازن محمد عماد الدين الحمصي</td>
      <td align="right" dir="ltr">1719032281</td>
      <td align="right" dir="ltr">-</td>
    </tr>
    <tr>
      <td align="right" dir="rtl">يوسف عمران الحمادة</td>
      <td align="right" dir="ltr">1723236657</td>
      <td align="right" dir="ltr">-</td>
    </tr>
    <tr>
      <td align="right" dir="rtl">بتول ياسر عيسى</td>
      <td align="right" dir="ltr">1718031243</td>
      <td align="right" dir="ltr">-</td>
    </tr>
  </tbody>
</table>
<br clear="all">
</div>
