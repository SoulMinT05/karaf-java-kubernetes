package org.example.consumer;

import org.example.api.GreetingService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class ConsumerActivator implements BundleActivator {
    @Override
    public void start(BundleContext context) {
        ServiceReference<?> ref = context.getServiceReference(GreetingService.class.getName());

        if (ref != null) {
            GreetingService service = (GreetingService) context.getService(ref);
            if (service != null) {
                String msg = service.greet("Tam Ng");
                System.out.println("msg: " + msg);
            } else {
                System.out.println("GreetingService could not be obtained");
            }
        } else {
            System.out.println("GreetingService reference not found");
        }
    }

    @Override
    public void stop(BundleContext context) {
        System.out.println("Consumer stopped");
    }
}
