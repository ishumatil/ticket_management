# Build Prompt - Blue Ticket Event Management Platform

## Main Prompt

Create a complete event management web application using Angular 19 based on the provided Figma design.

## Design Reference

**Figma Design URL:**
https://www.figma.com/design/gdMSG2LT7u3vyTlYnc0Ktn/BlueTicks---E-Ticketing-Platform--Community-?node-id=0-1&p=f&t=hAk7eB0o8iqauXc1-0

**Important:** Follow the Figma design exactly for:
- All visual styling (colors, typography, spacing, shadows, borders)
- Layout and component structure
- Responsive breakpoints
- Interactive states (hover, active, focus)
- Card designs and grid layouts
- Navigation and header styles
- Button styles and forms
- Icons and imagery placement

## Project Overview

Build a modern event ticketing and management platform called "Blue Ticket" with:
- **User-facing pages**: Browse and view events with detailed information
- **Admin dashboard**: Manage events, view analytics, and statistics
- **Fully responsive**: Mobile, tablet, and desktop optimized
- **UI-only implementation**: No backend functionality required

## Technical Requirements

### Framework & Architecture
- **Angular 19** with standalone components (no NgModules)
- **TypeScript** with strict mode
- **SCSS** for styling
- **Lazy-loaded routes** for performance optimization
- **Angular Universal** for SSR (Server-Side Rendering)
- Modern Angular patterns (signals, standalone components)

### Project Structure
```
src/app/
├── component/
│   ├── admin/
│   │   ├── dashboard/       # Admin dashboard component
│   │   └── events/          # Admin events management
│   ├── event-detail/        # Event detail page
│   └── user/
│       └── home/            # User home page
├── app.config.ts            # Application configuration
├── app.routes.ts            # Route definitions
└── app.ts                   # Root component
```

## Required Pages & Components

### 1. User Home Page (`/user`)
**Components to implement:**
- Header with logo, navigation, and auth buttons
- Featured Events section (grid layout)
- Category sections (Music & Concerts, Arts & Culture, etc.)
- Event cards with image, title, location, date, price, and CTA button
- Footer with links and newsletter signup

**Functionality:**
- Display multiple event categories
- Event cards with hover effects
- Responsive grid layouts

### 2. Event Detail Page (`/user/event/:id`)
**Components to implement:**
- Hero banner with event image and title
- Event information card (date, time, location, buy tickets button)
- Event description section
- FAQ accordion/list
- Similar events grid
- Same header and footer as home page

**Functionality:**
- Route parameter for event ID
- Display detailed event information

### 3. Admin Dashboard (`/admin/dashboard`)
**Components to implement:**
- Fixed sidebar navigation with logo and menu items
- Dashboard header with search and user profile
- Statistics cards (Events, Users, Revenue, Tickets)
- Charts section (Revenue overview, Popular categories)
- Recent events data table
- Action buttons (edit, delete)

**Functionality:**
- Display analytics and statistics
- Table with sample event data
- Navigation between admin pages

### 4. Admin Events Management (`/admin/events`)
**Components to implement:**
- Same sidebar as dashboard
- Page header with "Create New Event" button
- Search and filter controls (category, status, sort)
- Event cards in grid layout
- Event statistics on cards (revenue, views, tickets sold)
- Pagination controls

**Functionality:**
- Filter and search UI (no actual filtering needed)
- Grid layout of event cards
- Status badges (Active, Upcoming, Completed)
- Hover overlays with action buttons

## Routing Configuration

```typescript
Routes:
/ → Redirect to /user
/user → User home page
/user/event/:id → Event detail page
/admin → Redirect to /admin/dashboard
/admin/dashboard → Admin dashboard
/admin/events → Admin events management
```

**Implementation:**
- Use lazy loading for all routes
- Standalone component imports
- Proper route guards structure (no actual auth needed)

## Responsive Design Requirements

Follow Figma design breakpoints:

- **Mobile** (< 768px): Single column layouts, stack grids, collapsible navigation
- **Tablet** (768px - 1023px): 2-column grids, sidebar icon-only mode
- **Desktop** (1024px+): Full layouts with multi-column grids

## Sample Data Requirements

Include placeholder data for:
- 15+ events across multiple categories
- Various event statuses (Active, Upcoming, Completed)
- Price range: $20 - $95
- US city locations
- Mix of past and future dates
- Ticket sales at various completion levels
- Dashboard statistics (dummy numbers)

## Image Assets

- Use Unsplash placeholder images for all event images
- Include proper `alt` attributes for accessibility
- Use image parameters: `?w=[width]&auto=format&fit=crop&q=80`

## Code Quality Standards

- TypeScript strict mode enabled
- Proper type definitions for all variables
- Clean, readable code with meaningful variable names
- SCSS with proper nesting and organization
- Reusable component patterns where applicable
- Comments for complex logic

## Component Architecture

All components must be:
- **Standalone components** (no NgModules)
- Import `CommonModule` for directives (*ngIf, *ngFor)
- Import `RouterModule` for routing features
- Use proper lifecycle hooks (OnInit where needed)
- Implement proper TypeScript interfaces for data structures

## Build & Deployment

**Success criteria:**
- Build completes with: `ng build` (no errors)
- Dev server runs with: `ng serve`
- All routes accessible and functional
- Responsive design works across all screen sizes
- No console errors in browser
- Smooth animations and transitions
- Lazy loading works correctly

## Final Deliverables

1. ✅ Complete Angular 19 application
2. ✅ All HTML, SCSS, and TypeScript files
3. ✅ Configured routing with lazy loading
4. ✅ Global styles and reset
5. ✅ README.md with setup instructions
6. ✅ Clean build with no errors
7. ✅ UI matching Figma design

## Important Notes

- **Design First**: Always refer to Figma for visual specifications
- **UI Only**: No backend, API calls, or data persistence needed
- **Modern Angular**: Use latest features (signals, standalone components)
- **Performance**: Implement lazy loading for optimal load times
- **Accessibility**: Include proper ARIA labels and semantic HTML
- **Cross-browser**: Ensure compatibility with modern browsers

---

**To implement this project:**
1. Study the Figma design thoroughly
2. Set up Angular 19 project with standalone components
3. Build components matching the Figma layouts exactly
4. Implement routing with lazy loading
5. Add responsive styles following Figma breakpoints
6. Test on multiple screen sizes
7. Verify build completes successfully