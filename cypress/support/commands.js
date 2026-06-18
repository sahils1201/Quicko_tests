Cypress.Commands.add('login', (email, password) => {
  cy.visit('/login')
  cy.get('#email').type(email)
  cy.get('#password').type(password)
  cy.get('form').find('button').contains('Login').click()
  cy.url().should('eq', Cypress.config('baseUrl') + '/')
})
