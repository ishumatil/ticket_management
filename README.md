# Blue Ticket - Event Management Platform

A modern, full-featured event ticketing and management platform built with Angular 19. This application provides both a user-facing interface for browsing and booking events, and an admin dashboard for managing events, users, and analytics.

## 🌟 Features

### User Features
- **Event Browsing**: Browse events by categories (Music & Concerts, Arts & Culture, Sports, etc.)
- **Featured Events**: Highlighted events with special promotions
- **Event Details**: Comprehensive event information including date, location, pricing, and FAQs
- **Responsive Design**: Fully responsive UI that works on desktop, tablet, and mobile devices
- **Search & Filter**: Easy navigation and event discovery

### Admin Features
- **Dashboard Analytics**: Real-time statistics for events, users, revenue, and ticket sales
- **Event Management**: Create, view, edit, and delete events
- **Visual Charts**: Revenue overview and popular categories visualization
- **Event Grid View**: Card-based layout with quick actions (view, edit, delete)
- **Search & Filters**: Advanced filtering by category, status, and sorting options
- **Status Tracking**: Track event status (Active, Upcoming, Completed)

## 🛠️ Tech Stack

- **Framework**: Angular 19 (Standalone Components)
- **Language**: TypeScript
- **Styling**: SCSS
- **Routing**: Angular Router with Lazy Loading
- **SSR**: Angular Universal (Server-Side Rendering)
- **Build Tool**: Angular CLI with esbuild
- **Package Manager**: npm

## 📋 Prerequisites

Before you begin, ensure you have the following installed:
- Node.js (v18 or higher)
- npm (v9 or higher)
- Angular CLI (v19 or higher)

## 🚀 Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd event-management
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Run the development server**
   ```bash
   npm start
   # or
   ng serve
   ```

4. **Open your browser**
   Navigate to `http://localhost:4200/`

## 📁 Project Structure

```
event-management/
├── src/
│   ├── app/
│   │   ├── component/
│   │   │   ├── admin/
│   │   │   │   ├── dashboard/
│   │   │   │   │   ├── dashboard.html
│   │   │   │   │   ├── dashboard.scss
│   │   │   │   │   └── dashboard.ts
│   │   │   │   └── events/
│   │   │   │       ├── events.html
│   │   │   │       ├── events.scss
│   │   │   │       └── events.ts
│   │   │   ├── event-detail/
│   │   │   │   ├── event-detail.html
│   │   │   │   ├── event-detail.scss
│   │   │   │   └── event-detail.ts
│   │   │   └── user/
│   │   │       └── home/
│   │   │           ├── home.html
│   │   │           ├── home.scss
│   │   │           └── home.ts
│   │   ├── app.config.ts
│   │   ├── app.html
│   │   ├── app.routes.ts
│   │   └── app.ts
│   ├── styles.scss
│   └── index.html
├── angular.json
├── package.json
├── tsconfig.json
└── README.md
```

## 🗺️ Routes

### User Routes
| Route | Component | Description |
|-------|-----------|-------------|
| `/user` | Home | Main landing page with event listings |
| `/user/event/:id` | EventDetail | Detailed view of a specific event |

### Admin Routes
| Route | Component | Description |
|-------|-----------|-------------|
| `/admin` | Dashboard (redirect) | Redirects to dashboard |
| `/admin/dashboard` | Dashboard | Admin dashboard with statistics and charts |
| `/admin/events` | Events | Event management interface |

## 🎨 Design Features

### Color Scheme
- **Primary Blue**: `#2563eb`
- **Background**: `#f1f5f9`
- **Text Primary**: `#1e293b`
- **Text Secondary**: `#64748b`

### UI Components
- **Cards**: Event cards with hover effects and shadows
- **Buttons**: Multiple button styles (primary, outline, small)
- **Stats Cards**: Color-coded statistics with icons
- **Charts**: Bar charts and progress bars for analytics
- **Tables**: Responsive data tables with actions
- **Sidebar**: Fixed navigation sidebar for admin panel

## 📱 Responsive Design

The application is fully responsive with breakpoints:
- **Desktop**: 1024px and above
- **Tablet**: 768px - 1023px
- **Mobile**: Below 768px

## 🔧 Available Scripts

### Development
```bash
npm start          # Start development server
npm run build      # Build for production
npm run watch      # Build and watch for changes
npm test           # Run unit tests
```

### Production Build
```bash
npm run build      # Creates optimized production build
```

The build artifacts will be stored in the `dist/` directory.

## 🎯 Key Features Implementation

### Standalone Components
All components are built using Angular's standalone component architecture, eliminating the need for NgModules and improving tree-shaking and bundle size.

### Lazy Loading
Routes are lazy-loaded to improve initial load time:
```typescript
{
  path: 'admin/dashboard',
  loadComponent: () => import('./component/admin/dashboard/dashboard')
    .then(m => m.Dashboard)
}
```

### Server-Side Rendering (SSR)
The application uses Angular Universal for SSR, improving SEO and initial page load performance.

## 📊 Admin Dashboard Features

### Statistics Cards
- Total Events with growth percentage
- Total Users with growth metrics
- Revenue tracking
- Tickets Sold analytics

### Charts
- Revenue overview with bar chart
- Popular categories with progress bars
- Recent events table

### Event Management
- Grid view with event cards
- Search and filter functionality
- Status badges (Active, Upcoming, Completed)
- Quick actions (View, Edit, Delete)
- Pagination support

## 🚧 Future Enhancements

- [ ] User authentication and authorization
- [ ] Payment gateway integration
- [ ] Email notifications
- [ ] Booking management system
- [ ] User profile management
- [ ] Advanced analytics and reporting
- [ ] Real-time updates using WebSockets
- [ ] Event calendar view
- [ ] QR code generation for tickets
- [ ] Social media integration

## 🐛 Known Issues

- Dynamic route prerendering requires `getPrerenderParams` (configured to use Client-side rendering)
- Some Unsplash images may require updated URLs

## 📝 License

This project is licensed under the MIT License.

## 👥 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📧 Contact

For any queries or support, please contact: support@blueticket.com

## 🙏 Acknowledgments

- Angular Team for the amazing framework
- Unsplash for placeholder images
- Design inspiration from modern event platforms

---

**Built with ❤️ using Angular 19**
