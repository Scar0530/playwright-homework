# playwright-homework
1. Recomended locators vs CSS/XPATH
    რეკომენდირებული ლოკატორები უფრო მარტივი და სტაბილურია რადგან ნაკლებად არიან დამოკიდებული DOM სტრუქტურაზე
    CSS/XPATH-ის გამოყენებისას კი DOM სტრუქტურა თუ შეიცვალა შეიცვლება ლოკატორებიც და ტესტები ჩავარდება
2. filter() vs nested locators
    filter() არჩევს მშობელ ელემენტს კონკრეტული პირობის მიხედვით ხოლო nested locators ეძებს მის შიგნით შვილობილ ელემენტებს
3. Playwright vs AssertJ
    AssertJ გამოიყენება Java კოლექციების შესამოწმებლად ხოლო Playwright კი UI ელემენტების და მათი მდგომარეობის შესამოწმებლად
4. Why `Thread.sleep()` should not be used.
    Playwright ავტომატურად ელოდება საჭირო UI მდგომარეობას ამიტომ Thread.sleep() ზედმეტია და ტესტს ანელებს.
5. data-testid / data-test
    DemoQA ფორმის ელემენტებში data-testid და data-test ატრიბუტები ვერ აღმოვაჩინე ამიტომ ისინი არ გამომიყენებია

Homework 4

1. რატომ მუშაობს selectOption() native select-ზე, მაგრამ არა Autocomplete-ზე?
   selectOption() მუშაობს HTML <select> ელემენტზე, ხოლო Autocomplete ჩვეულებრივი input-ია და შემოთავაზებიდან არჩევას საჭიროებს.
2. რატომ შეიძლება ორ iframe-ში ერთი და იგივე ID არსებობდეს?
   თითოეულ iframe-ს საკუთარი DOM დოკუმენტი აქვს, ამიტომ ID-ები ერთმანეთთან კონფლიქტს არ ქმნის.
3. რატომ უნდა დავარეგისტრიროთ waitForPopup() ან Dialog Handler დაკლიკებამდე?
   იმისთვის, რომ Popup-ის ან Dialog-ის გამოჩენის მოვლენა არ გამოგვრჩეს.
4. რა ემართება დროებით Download ფაილს BrowserContext-ის დახურვისას? 
   დროებითი ფაილი იშლება. მის შესანარჩუნებლად ვიყენებთ download.saveAs() მეთოდს.