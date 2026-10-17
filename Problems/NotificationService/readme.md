Functional req : 
Support multiple channels: Email, SMS, Push.
Support user notification preferences.
Support different notification types/events like order placed, payment failed, etc.
Support notification templates for different notification types.



1. Notification service is your backend from which you send the notification to the user 
2. Notification will have always have 2 things : Channel and Type | Template always maps to the Type
3. Notification service will contain 2 maps which are initialized in the constructor itself: 
    1. { Channel, ChannelStrat } ===  { EMAIL, EmailStrategy } { SMS, SMSStrategy } { PUSH, PushStrategy  }
    2. { Type, Template } ===  { ORDER_CREATED , OrderCreatedTemplate } { ORDER_DISPATCH, OrderCreatedTemplate } ....

4. send from client(BE) will be send(message, userPreference, type)  MUT ==== userPref we get the channels he has subbed to, from type we get template