Feature: Best Buy Store Application

  As a user i want to test best buy store Application

  @sanity
  Scenario Outline: Verify CRUD operation of best buy store app
    Given Best buy application is running
    When I create a new store by providing the information name "<name>" type "<type>" lat "<lat>" lng "<lng>" address "<address>" address "<address2>" city "<city>" state "<state>" zip "<zip>" hours "<hours>"
    Then  I verify that the store with name "<name>" is created
    And I update the store by providing the information name "<name>" type "<type>" lat "<lat>" lng "<lng>" address "<address>" address "<address2>" city "<city>" state "<state>" zip "<zip>" hours "<hours>"
    Then The store with name "<name>" is update successfully
    And I delete the store that created with name "<name>"
    Then The store deleted successfully from the application
    Examples:
      | name        | type    | lat       | lng        | address            | address2               | city       | state | zip   | hours                                                                         |
      | Minnetonka  | BigBox  | 44.969658 | -93.449539 | 13513 Ridgedale Dr | 13513 Ridgedale Dr new | Hopkins    | MN    | 55305 | Mon: 10-9; Tue: 10-9; Wed: 10-9; Thurs: 10-9; Fri: 10-9; Sat: 10-9; Sun: 10-8 |
      | Minnetonka1 | BigBox1 | 44.868658 | -93.898539 | 24 Ridgedale Dr    | 28 Ridgedale Dr new    | newHopkins | MNVP  | 66984 | Mon: 10-9; Tue: 10-9; Wed: 10-9; Thurs: 10-9; Fri: 10-9; Sat: 10-5            |