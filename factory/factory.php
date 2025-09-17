<?php
interface Notifier {
    public function send(string $message);
}

class EmailNotifier implements Notifier {
    public function send(string $message) {
        echo "Email: $message\n";
    }
}

class SmsNotifier implements Notifier {
    public function send(string $message) {
        echo "SMS: $message\n";
    }
}

class NotifierFactory {
    public static function create(string $type): Notifier {
        switch(strtolower($type)) {
            case 'email': return new EmailNotifier();
            case 'sms': return new SmsNotifier();
            default: throw new Exception('Unknown notifier type');
        }
    }
}

// Usage
$notifier = NotifierFactory::create('email');
$notifier->send('Hello Factory Pattern!');