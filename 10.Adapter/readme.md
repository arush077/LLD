It is used to connect 2 incompatible things/interfaces
when their method signatures/return types are different 
3rd party class == Adaptee


## WITHOUT Adapter
```text
              OUR SYSTEM(TargetClass)        3RD PARTY (Adaptee)
                 ┌─────────────-┐            ┌──────────────┐
CLIENT --------> │PaymentService│-----XX---->│PaymentGateway│
                 └──────┬─────-─┘            └──────┬───────┘
                        │                           │
              boolean pay(int amount)       String makePayment(String amount)
```


## WITH Adapter 
```text
                  OUR SYSTEM(TargetClass)           3RD PARTY (Adaptee)
                 ┌─────────────┐                  ┌──────────────┐
CLIENT --------> │PaymentService│                 │PaymentGateway│
                 └──────┬──────┘                  └──────┬───────┘
                        ▲                                |
                        │                                │
                        │                        ┌───────┴────────┐
                        └───────────────────────-│ PaymentAdapter │ 
                                                 └───────-────────┘
                                        ( converts 3rdPartyClass to TargetClass )
```                     


```  
Approach Without Adapter

We can obviously typecast and make tweaks in the PaymentService method after the PaymentGateway methods returns us the result.
But When we use multiple third party services ----> Khel khatam, lot of bloat code would be there in PaymentService.

BEST ====> for every incompatible 3rd party application, just make an adapter.

So if we have 2 incompatible 3rd party classes
RazorPayGateway
PayPalGateway

then we will make Adapters for both
RazorPayAdapter
PayPalAdapter
```  