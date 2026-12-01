export type UserRole = 'DRIVER' | 'MANAGER' | 'MECHANIC' | 'ADMIN';

export interface VehicleDto {
  id: number;
  registrationNumber: string;
  make: string;
  model: string;
  status: string;
  currentOdometer?: number;
  assignedDriverName?: string;
}

export interface VehicleRequestDto {
  id?: number;
  vehicleId: number;
  driverId: number;
  requestedStartAt: string;
  requestedEndAt: string;
  purpose: string;
  status?: string;
}

export interface ApiErrorDto {
  message: string;
  status?: number;
  details?: Record<string, string>;
}