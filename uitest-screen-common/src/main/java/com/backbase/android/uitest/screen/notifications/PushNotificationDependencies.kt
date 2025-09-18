import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.backbase.mobilenotifications.core.component.PushNotificationService
import com.backbase.mobilenotifications.core.model.RemoteMessage
import org.koin.core.definition.Definition

private val testPushNotificationService = object : PushNotificationService {
    override val notification: LiveData<RemoteMessage>
        get() = MutableLiveData()
    override val token: LiveData<String>
        get() = MutableLiveData()
}

private val testPushNotificationServiceDefinition: Definition<PushNotificationService> =
    { testPushNotificationService }

//val testPushNotificationConfiguration = PushNotificationConfiguration {
//    pushNotificationServiceDefinition = { testPushNotificationServiceDefinition }
//}
