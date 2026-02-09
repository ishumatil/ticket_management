import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';

@Component({
  selector: 'app-event-detail',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './event-detail.html',
  styleUrl: './event-detail.scss'
})
export class EventDetail implements OnInit {
  eventId!: number;

  constructor(private route: ActivatedRoute) {}

  ngOnInit() {
    this.eventId = +this.route.snapshot.paramMap.get('id')!;
    // Fetch event details using this.eventId
  }
}