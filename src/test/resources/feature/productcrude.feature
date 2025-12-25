Feature: Best Buy Product Application

  As a user i want to test best buy product Application
  @smoke
  Scenario Outline: Verify CRUD operation of best buy product app
    Given Best buy application is running
    When I create a new product by providing the information name "<name>" type "<type>" upc "<upc>" description "<description>" manufacturer "<manufacturer>" model "<model>" url "<url>" image "<image>" price "<price>" shipping "<shipping>"
    Then  I verify that the product with name "<name>" is created
    And I update the product with information name "<name>" type "<type>" upc "<upc>" description "<description>" manufacturer "<manufacturer>" model "<model>" url "<url>" image "<image>" price "<price>" shipping "<shipping>"
    Then The product with name "<name>" is update successfully
    And I delete the product that created with name "<name>"
    Then The product deleted successfull from the application
    Examples:
      | name                              | type             | price | shipping | upc          | description             | manufacturer | model     | url                                                                                                      | image                                                                 |
      | Duracell - AAA Batteries (2-Pack) | HardGood New     | 5     | 0        | 041333424019 | Compatible with s2-pack | Duracell     | MN2400B4Z | http://www.bestbuy.com/site/duracell-aaa-batteries-4-pack/43900.p?id=1051384074145&skuId=43900&cmp=RMXCC | http://img.bbystatic.com/BestBuy_US/images/products/4390/43900_sa.jpg |
      | Duracell - AAA Batteries (3-Pack) | HardGood Updated | 6     | 0        | 041333424020 | Compatible with s3-pack | Duracell new | MN2400B4U | http://www.bestbuy.com/site/duracell-aaa-batteries-4-pack/43900.p?id=1051384074145&skuId=43900&cmp=RMXCC | http://img.bbystatic.com/BestBuy_US/images/products/4390/43900_sa.jpg |