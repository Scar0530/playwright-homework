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

TestNG1

CartQuantityUpdateTest-ში საიტის ბაგის გამო ბოლო ტესტი ფეილდება. დავურთავ Screenshot-ებს PR-შიც.

### Run commands

A: Catalog groups (XML suite)
```
mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testng1-catalog.xml
```

B: Checkout flow (normal / out of stock)
```
mvn clean test -Dtest=CheckoutFlowTest
mvn clean test -Dtest=CheckoutFlowTest -Ddemo.outOfStock=true
```

C: Cart scenarios
```
mvn clean test -Dtest=CartPersistenceTest
mvn clean test -Dtest=RemoveLastCartItemTest
mvn clean test -Dtest=CartQuantityUpdateTest
mvn clean test -Dtest=CartPersistenceTest,RemoveLastCartItemTest,CartQuantityUpdateTest
```

### Notes

- A: `catalogAvailability` is in `smoke` and `regression`, so it runs twice. `catalogExport` is also `slow`, which Fast smoke excludes, so it runs once. `@BeforeTest` runs 2 times, `@BeforeMethod` and `@AfterMethod` 4 times each.
- B: `priority` only sets the order. `dependsOnGroups` and `dependsOnMethods` skip a test when its dependency fails. The `checkStock` failure in the out-of-stock run is intentional.

TestNG2

### Run commands

Retry Tests
```
mvn test -Dtest=CatalogRetryTest -Ddemo.successOnAttempt=3
mvn test -Dtest=CatalogRetryTest -Ddemo.successOnAttempt=4
```

Cross-browser Execution
```
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng2-cross-browser.xml
```

Cross-browser Parallel
```
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng2-parallel.xml
```
Cross-devices
```
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng2-cross-devices.xml
```

- A failed assertion usually means a real defect, so retrying it can hide the bug.
- TestNG retry reruns the whole test method. Playwright auto-waiting waits for one action or assertion inside the same run.
- 