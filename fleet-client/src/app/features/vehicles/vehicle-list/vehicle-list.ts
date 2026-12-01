import { Component, inject, OnInit, signal } from '@angular/core';
import { VehicleDto } from '../../../core/fleet.models';
import { VehicleService } from '../vehicle';

@Component({
  selector: 'app-vehicle-list',
  imports: [],
  templateUrl: './vehicle-list.html',
  styleUrl: './vehicle-list.css',
})
export class VehicleList implements OnInit {
  private vehicleService = inject(VehicleService);

  vehicles = signal<VehicleDto[]>([]);
  loading = signal(false);
  error = signal<string | null>(null);

  ngOnInit(): void {
    this.loadVehicles();
  }

  loadVehicles(): void {
    this.loading.set(true);
    this.error.set(null);

    this.vehicleService.getVehicles().subscribe({
      next: (data) => {
        this.vehicles.set(data);
        this.loading.set(false);
      },
      error: () => {
        this.error.set('Could not load vehicles from the server.');
        this.loading.set(false);
      },
    });
  }
}