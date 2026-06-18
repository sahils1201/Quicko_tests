describe('Quicko E2E', () => {
  it('TC01 - Verify Home Page Loads', () => {
    cy.intercept('GET', '**/api/category/get').as('getCategories')

    cy.visit('/')
    cy.wait('@getCategories')

    cy.get('img[alt="logo"]').should('be.visible')
    cy.get('img[alt="banner"]').should('be.visible')
    cy.get('.grid.grid-cols-5 img').should('have.length.at.least', 1)
  })

  it('TC02 - Verify Login Page Renders', () => {
    cy.visit('/login')

    cy.get('#email').should('be.visible')
    cy.get('#password').should('be.visible')
    cy.get('button').contains('Login').should('be.visible')
    cy.contains("Don't have account?").should('be.visible')
  })

  it('TC03 - Verify Cart Page Loads', () => {
    cy.visit('/cart')

    cy.contains('h2', 'Cart').should('be.visible')
    cy.contains('Shop Now').should('be.visible')
  })

  it('TC04 - Verify Navigate Login to Register', () => {
    cy.visit('/login')

    cy.contains('Register').click()
    cy.url().should('include', '/register')
    cy.contains('Welcome to Quicko').should('be.visible')
    cy.get('#name').should('be.visible')
  })

  it('TC05 - Verify Add Address When Logged In', () => {
    const uniqueId = Date.now()

    cy.login(Cypress.env('TEST_EMAIL'), Cypress.env('TEST_PASSWORD'))

    cy.visit('/dashboard/address')
    cy.contains('button', 'Add Address').click()

    cy.contains('h2', 'Add Address').should('be.visible')
    cy.get('#addressline').type(`123 Test Street ${uniqueId}`)
    cy.get('#city').type('Ames')
    cy.get('#state').type('Iowa')
    cy.get('#pincode').type('50010')
    cy.get('#country').type('USA')
    cy.get('#mobile').type('5551234567')
    cy.get('button[type="submit"]').contains('Submit').click()

    cy.contains(`123 Test Street ${uniqueId}`).should('be.visible')
    cy.contains('Ames').should('be.visible')
  })

  it('TC06 - Verify Product Browsing From Home Category', () => {
    cy.intercept('GET', '**/api/category/get').as('getCategories')
    cy.intercept('POST', '**/api/product/get-product-by-category').as('getProducts')

    cy.visit('/')
    cy.wait('@getCategories')

    cy.get('.grid.grid-cols-5 .w-full.h-full').first().click()
    cy.wait('@getProducts')

    cy.url().should('match', /\/.+\/.+/)
    cy.get('.grid.grid-cols-1.md\\:grid-cols-3 a').should('have.length.at.least', 1)
  })
})
